package com.chosik.project.common.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chosik.project.domain.Failure
import com.chosik.project.domain.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlin.coroutines.cancellation.CancellationException


fun <T> ViewModel.executeTask(
    onSuccess: (T) -> Unit,
    onFailure: (Failure) -> Unit,
    task: suspend () -> Result<T>,
) {
    viewModelScope.launch {
        try {
            val result = task.invoke()
            withContext(Dispatchers.Main) {
                when (result) {
                    is Result.Success -> onSuccess.invoke(result.data)
                    is Result.Error -> onFailure.invoke(result.error)
                }
            }
        } catch (e: Throwable) {
            withContext(Dispatchers.Main) {
                onFailure.invoke(Failure.Others)
            }
        }
    }
}

fun <T> ViewModel.executeTask(
    showLoading: () -> Unit,
    hideLoading: () -> Unit,
    onSuccess: (T) -> Unit,
    onFailure: (Failure) -> Unit,
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    task: suspend () -> Result<T>,
) {
    viewModelScope.launch {
        showLoading()

        try {
            val result = withContext(dispatcher) {
                task()
            }

            when (result) {
                is Result.Success -> onSuccess(result.data)
                is Result.Error -> onFailure(result.error)
            }

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            onFailure(Failure.Others)
        } finally {
            hideLoading()
        }
    }
}