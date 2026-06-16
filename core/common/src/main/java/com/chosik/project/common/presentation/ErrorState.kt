package com.chosik.project.common.presentation

import androidx.annotation.DrawableRes
import com.chosik.project.domain.Failure


sealed class ErrorState {
    object None : ErrorState()
    data class Dialog(
        val title: String,
        val description: String? = "",
        @DrawableRes val icon: Int = 0,
        val actionCode: String = "NONE",
        val textPrimaryButton: String = "CONTINUE",
        val textSecondaryButton: String = "",
        val doOnDismiss: () -> Unit = {},
        val doOnAction: () -> Unit = {},
        val doOnSecondaryButton: () -> Unit = {}
    ) : ErrorState()
    data class DialogOptions(
        val title: String,
        val description: String? = "",
        @DrawableRes val icon: Int = 0,
        val actionCode: String = "NONE",
        val textPrimaryButton: String = "CONTINUE",
        val textSecondaryButton: String = "",
        val doOnDismiss: () -> Unit = {},
        val doOnAction: () -> Unit = {},
        val doOnSecondaryButton: () -> Unit = {}
    ) : ErrorState()
    data class DialogFailure(
        val failure: Failure,
        val actionCode: String = "NONE",
        val doOnDismiss: () -> Unit = {},
        val doOnAction: () -> Unit = {},
    ): ErrorState()
    data class DialogCustom(
        val title: String,
        val description: String? = "",
        @DrawableRes val icon: Int = 0,
        val actionCode: String = "NONE",
        val textPrimaryButton: String = "CONTINUE",
        val textSecondaryButton: String = "",
        val doOnDismiss: () -> Unit = {},
        val doOnAction: () -> Unit = {},
        val doOnSecondaryButton: () -> Unit = {},
        val showTwoButtons: Boolean = true
    ) : ErrorState()

    data class ShowToast(val text: String) : ErrorState()
}


