package com.chosik.project.designsystem

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.chosik.project.designsystem.ui.NoConnectivityScreen
import com.chosik.project.designsystem.warning.WarningDialog
import com.chosik.project.designsystem.warning.WarningOptionsDialog
import com.chosik.project.common.presentation.ErrorState
import com.chosik.project.domain.Failure


@Composable
fun BaseScreen(
    showConnectivity: Boolean = false,
    showSSlCertificate: Boolean = false,
    showIcon: Boolean = true,
    statusProgress: Boolean = false,
    messageLoading: String = "Espere un momento",
    errorState: ErrorState = ErrorState.None,
    onDismis: () -> Unit = {},
    onPrimaryButtomClick: (actionCode: String) -> Unit = {},
    onSecondaryButtomClick: (actionCode: String) -> Unit = {},
    onPrimaryButtomConnectivityClick: () -> Unit = {},
    onBackPressed: () -> Unit = {}
) {

    val context = LocalContext.current

    when (errorState) {
        is ErrorState.Dialog -> {
            WarningDialog(
                title = errorState.title,
                show = true,
                onPrimaryClickedButton = {
                    onPrimaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnAction.invoke()
                },
                message = errorState.description ?: "",
                onSecondaryClickedButton = {
                    onSecondaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnSecondaryButton.invoke()
                },
                onDismiss = onDismis,
                primaryTextButton = errorState.textPrimaryButton,
                icon = if (showIcon) R.drawable.ic_info else 0,
                secondaryTextButton = errorState.textSecondaryButton
            )

        }

        is ErrorState.DialogFailure -> {
            when (errorState.failure) {
                is Failure.NetworkLost -> {
                    NoConnectivityScreen(
                        tryAgain = { errorState.doOnAction.invoke() },
                        goToSettings = {},
                        showSecondaryButton = false
                    )
                }

                is Failure.Internal -> {
                    WarningDialog(
                        show = true,
                        primaryTextButton = "Entendido",
                        onPrimaryClickedButton = { errorState.doOnAction.invoke() },
                        message = "Tuvimos problemas al procesar la información. Por favor, vuelve a intentarlo.",
                        title = "Ocurrió un error",
                        onDismiss = { errorState.doOnAction.invoke() }
                    )
                }

                is Failure.BadRequest -> {
                    WarningDialog(
                        show = true,
                        primaryTextButton = "Entendido",
                        onPrimaryClickedButton = { errorState.doOnAction.invoke() },
                        message = "Tuvimos problemas al procesar la información. Por favor, vuelve a intentarlo.",
                        title = "Ocurrió un error",
                        onDismiss = { errorState.doOnAction.invoke() }
                    )
                }

                else -> {
                    WarningDialog(
                        show = true,
                        primaryTextButton = "Entendido",
                        onPrimaryClickedButton = { errorState.doOnAction.invoke() },
                        message = "Tuvimos problemas al procesar la información. Por favor, vuelve a intentarlo.",
                        title = "Ocurrió un error",
                        onDismiss = { errorState.doOnAction.invoke() }
                    )
                }
            }
        }


        is ErrorState.ShowToast -> {
            Toast.makeText(context, errorState.text, Toast.LENGTH_SHORT).show()
        }

        is ErrorState.DialogOptions -> {

            WarningOptionsDialog(
                show = true,
                title = stringResource(id = R.string.btn_continue),
                message = stringResource(id = R.string.you_will_lose_your_progress),
                onPrimaryButton = {
                    onPrimaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnAction.invoke()
                },
                onSecondaryButton = {
                    onSecondaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnSecondaryButton.invoke()
                },
                onDismiss = onDismis,
                showMessage = true
            )
        }

        is ErrorState.DialogCustom -> {
            WarningOptionsDialog(
                show = true,
                title = errorState.title,
                onPrimaryButton = {
                    onPrimaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnAction.invoke()
                },
                message = errorState.description ?: "",
                onSecondaryButton = {
                    onSecondaryButtomClick.invoke(errorState.actionCode)
                    errorState.doOnSecondaryButton.invoke()
                },
                onDismiss = onDismis,
                primaryTextButton = errorState.textPrimaryButton,
                secondaryTextButton = errorState.textSecondaryButton,
                showMessage = true,
                showTwoButtons = errorState.showTwoButtons,
                isUppercaseSecondaryText = false
            )
        }

        else -> {}
    }

    if (showConnectivity) {
        NoConnectivityScreen(
            tryAgain = onPrimaryButtomConnectivityClick,
            goToSettings = {},
            showSecondaryButton = false
        )
    }
    /*  if (showSSlCertificate) {
          CertificatePinningErrorScreen(onDismiss = { }, onClickedContinue = {
              restartApp(context)
          })
      }

      val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

      val backCallback = remember {
          object : OnBackPressedCallback(true) {
              override fun handleOnBackPressed() {
                  onBackPressed.invoke()
              }
          }
      }

      DisposableEffect(backDispatcher) {
          backDispatcher?.addCallback(backCallback)
          onDispose {
              backCallback.remove()
          }
      }*/
}

