package com.chosik.project.common.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<UI_STATE, INTENT, NAVIGATION> : ViewModel() {
    private val initialState: UI_STATE by lazy { createInitialState() }
    private val _uiState: MutableStateFlow<UI_STATE> = MutableStateFlow(initialState)

    val uiState = _uiState.asStateFlow()

    //    private val intents: MutableSharedFlow<INTENT> = MutableSharedFlow()
    private val intents = MutableSharedFlow<INTENT>(
        extraBufferCapacity = 64
    )

    private val _errorState: MutableStateFlow<ErrorState> = MutableStateFlow(ErrorState.None)
    val errorState = _errorState.asStateFlow()

    //  private val _navigation: MutableSharedFlow<NAVIGATION> = MutableSharedFlow()
    private val _navigation = MutableSharedFlow<NAVIGATION>(
        extraBufferCapacity = 1
    )
    val navigation = _navigation.asSharedFlow()

    init {
        subscribeIntents()
    }

    private fun subscribeIntents() {
        viewModelScope.launch {
            try {
                intents.collect { intent ->
                    handleIntent(intent)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun setIntent(intent: INTENT) {
        viewModelScope.launch {
            intents.emit(intent)
        }
    }

    protected fun setUiState(reducer: UI_STATE.() -> UI_STATE) {
        /*val newState = _uiState.value.reducer()
        _uiState.value = newState*/
        _uiState.update { currentState ->
            currentState.reducer()
        }
    }

    protected fun setErrorState(error: ErrorState) {
        _errorState.value = error
    }

    protected fun goNavigation(navigation: NAVIGATION) {
        viewModelScope.launch {
            _navigation.emit(navigation)
        }
    }

    protected abstract fun createInitialState(): UI_STATE

    protected abstract suspend fun handleIntent(intent: INTENT)


    /*
    fun showDialog(state: ErrorState) {
        viewModelScope.launch {
            _errorState.emit(state)
        }
    }

    fun hideDialog() {
        viewModelScope.launch {
            _errorState.emit(ErrorState.None)
        }
    }*/
    fun showDialog(state: ErrorState) {
        _errorState.value = state
    }

    fun hideDialog() {
        _errorState.value = ErrorState.None
    }

}