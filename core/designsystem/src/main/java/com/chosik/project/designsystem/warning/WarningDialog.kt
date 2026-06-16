package com.chosik.project.designsystem.warning

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.chosik.project.designsystem.button.PrimaryButtonComponent
import com.chosik.project.designsystem.button.SecondaryButtonComponent
import com.chosik.project.designsystem.SeparatorVerticalComponent
import com.chosik.project.designsystem.theme.Content_Modal

@Composable
fun WarningDialog(
    show: Boolean,
    title: String = "",
    message: String = "",
    @DrawableRes icon: Int = 0,
    primaryTextButton: String,
    onPrimaryClickedButton: () -> Unit,
    secondaryTextButton: String = "",
    onSecondaryClickedButton: () -> Unit = {},
    onDismiss: () -> Unit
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
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp)
                ) {

                    SeparatorVerticalComponent(height = 30.dp)

                    if (icon != 0) {
                        Icon(
                            painter = painterResource(id = icon),
                            contentDescription = "",
                            modifier = Modifier.size(40.dp),
                            tint = Color.White
                        )
                    }
                    SeparatorVerticalComponent(height = 26.dp)
                    if (title.isNotEmpty()) {
                        Text(
                            text = title,
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.fillMaxWidth()
                        )
                        SeparatorVerticalComponent(height = 12.dp)
                    }

                    if (message.isNotEmpty()) {
                        Text(
                            text = message,
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    SeparatorVerticalComponent(height = 25.dp)
                    PrimaryButtonComponent(
                        onClicked = {
                            onPrimaryClickedButton()
                            onDismiss()
                        },
                        name = primaryTextButton
                    )
                    if (secondaryTextButton.isNotEmpty()) {
                        SeparatorVerticalComponent(height = 8.dp)
                        SecondaryButtonComponent(
                            onClicked = {
                                onSecondaryClickedButton()
                                onDismiss()
                            },
                            name = secondaryTextButton
                        )
                    }
                    SeparatorVerticalComponent(height = 30.dp)
                }
            }
        }
    }
}


@Preview
@Composable
fun PreviewWarningDialog() {
    WarningDialog(
        show = true,
        primaryTextButton = "Volver al inicio",
        onPrimaryClickedButton = { },
        message = "Mensaje sss",
        title = "Algo no salió bien",
        onDismiss = {}
    )
}
