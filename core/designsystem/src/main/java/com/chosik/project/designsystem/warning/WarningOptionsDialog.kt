package com.chosik.project.designsystem.warning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.chosik.project.designsystem.button.PrimaryButtonComponent
import com.chosik.project.designsystem.button.SecondaryButtonComponent
import com.chosik.project.designsystem.R
import com.chosik.project.designsystem.SeparatorHorizontalComponent
import com.chosik.project.designsystem.SeparatorVerticalComponent
import com.chosik.project.designsystem.theme.Content_Modal

import pe.com.bancomercio.designsystem.theme.ThemeApp

@Composable
fun WarningOptionsDialog(
    show: Boolean,
    onPrimaryButton: () -> Unit,
    onSecondaryButton: () -> Unit = {},
    onDismiss: () -> Unit,
    title: String = stringResource(id = R.string.sure_to_go_out),
    message: String = stringResource(id = R.string.your_lost_process),
    primaryTextButton: String = stringResource(id = R.string.yes_btn),
    secondaryTextButton: String = stringResource(id = R.string.no_btn),
    showMessage: Boolean = true,
    showTwoButtons: Boolean = true,
    isUppercaseSecondaryText: Boolean = true,
) {
    if (show) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(
                dismissOnClickOutside = false,
                dismissOnBackPress = false
            )
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Content_Modal,
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(
                        start = 20.dp,
                        end = 20.dp,
                        top = 28.dp,
                        bottom = 28.dp
                    )
                ) {


                    Text(
                        text = title,
                        textAlign = TextAlign.Center,
                        color = Color.White,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )


                    if (showMessage) {
                        SeparatorVerticalComponent(height = 18.dp)
                        Text(
                            text = message,
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            fontSize = 15.sp,
                            style = TextStyle(
                                fontWeight = FontWeight.Normal  ,
                                fontSize = 18.sp
                            )
                        )
                    }

                    SeparatorVerticalComponent(height = 25.dp)

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        if (showTwoButtons) {
                            SecondaryButtonComponent(
                                onClicked = {
                                    onPrimaryButton()
                                    onDismiss()
                                },
                                name = primaryTextButton.uppercase(),
                                fillMaxWidth = false
                            )
                            SeparatorHorizontalComponent(width = 16.dp)
                        }
                        PrimaryButtonComponent(
                            onClicked = {
                                onSecondaryButton()
                                onDismiss()
                            },
                            name = if (isUppercaseSecondaryText) secondaryTextButton.uppercase() else secondaryTextButton,
                            fillMaxWidth = false
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewWarningOptionsDialog() {
    ThemeApp {
        WarningOptionsDialog(
            show = true,
            onPrimaryButton = {},
            onDismiss = {},
            title = "¿Estás seguro que quieres salir?",
            message = "Al cerrar, perderás tu progreso.",
            primaryTextButton = "SI",
            secondaryTextButton = "No",
            showMessage = true,
            showTwoButtons= false,
            onSecondaryButton = {}
        )
    }
}
