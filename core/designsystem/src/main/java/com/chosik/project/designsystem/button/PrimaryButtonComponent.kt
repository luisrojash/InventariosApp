package com.chosik.project.designsystem.button

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chosik.project.designsystem.theme.Button_Primary_OFF
import com.chosik.project.designsystem.theme.Button_Primary_ON
import com.chosik.project.designsystem.theme.Primary_Btn_Text_OFF
import com.chosik.project.designsystem.theme.Primary_Btn_Text_ON
import com.chosik.project.designsystem.theme.Shadow_Button
import androidx.compose.ui.graphics.Shadow


@Composable
fun PrimaryButtonComponent(
    modifier: Modifier = Modifier,
    onClicked: () -> Unit,
    name: String,
    isEnabled: Boolean = true,
    fillMaxWidth: Boolean = false,
    typeButton: TypeButton = TypeButton.DEFAULT,
    sizeButton: SizeButton = SizeButton.REGULAR,
    @DrawableRes leftIcon: Int = 0,
    @DrawableRes rightIcon: Int = 0,
    fitWidth: Dp = 0.dp,
    showLoading: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val newModifier = if (fillMaxWidth)
        modifier
            .height(sizeButton.height)
            .fillMaxWidth()
    else if (fitWidth == 0.dp) modifier
        .height(sizeButton.height)
        .wrapContentWidth() else
        modifier
            .height(sizeButton.height)
            .width(fitWidth)

    val shadowModifier = if (pressed)
        newModifier.shadow(
            color = Shadow_Button,
            borderRadius = 30.dp,
            offsetX = 0.dp,
            offsetY = 0.dp,
            spread = 1.dp,
            blurRadius = 10.dp
        )
    else newModifier

    val textColor = if (isEnabled) Primary_Btn_Text_ON
    else Primary_Btn_Text_OFF

    val textStyle = if (pressed)
        MaterialTheme.typography.headlineMedium.copy(
            shadow = Shadow(
                color = Color.White.copy(alpha = 0.8f),
                offset = Offset(0f, 0f),
                blurRadius = 4f
            )
        )
    else MaterialTheme.typography.headlineMedium

    val buttonContent =
        if (isEnabled) Button_Primary_ON else Button_Primary_OFF

    Box(
        contentAlignment = Alignment.Center,
        modifier = shadowModifier
            .clickable(
                enabled = isEnabled && !showLoading,
                indication = null,
                interactionSource = interactionSource
            ) {
                onClicked()
            }
            .clip(RoundedCornerShape(30.dp))
            .background(buttonContent)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(start = 26.dp, end = 26.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                if (typeButton == TypeButton.ICON) {
                    if (leftIcon != 0) Icon(
                        painter = painterResource(id = leftIcon),
                        contentDescription = "left icon button",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = name,
                    fontSize = 16.sp,
                    color = textColor,
                    style = textStyle.copy(fontWeight = FontWeight.Bold),
                )

                if (typeButton == TypeButton.ICON) {
                    if (rightIcon != 0) Icon(
                        painter = painterResource(id = rightIcon),
                        contentDescription = "right icon button",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}


@Preview
@Composable
fun PreviewPrimaryButtonComponent() {
        PrimaryButtonComponent(onClicked = {}, name = "Ingresar", fillMaxWidth = true)
}