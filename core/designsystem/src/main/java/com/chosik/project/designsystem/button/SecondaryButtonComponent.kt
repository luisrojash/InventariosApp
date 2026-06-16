package com.chosik.project.designsystem.button

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chosik.project.designsystem.theme.Button_Secondary_OFF
import com.chosik.project.designsystem.theme.Button_Secondary_ON

@Composable
fun SecondaryButtonComponent(
    modifier: Modifier = Modifier,
    onClicked: () -> Unit,
    name: String,
    isEnabled: Boolean = true,
    fillMaxWidth: Boolean = false,
    textSize: TextUnit = 16.sp,
    fitWidth: Dp = 0.dp,
    fillMaxHeight: Boolean = true,
    showLine: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val newModifier = if (fillMaxWidth)
        modifier
            .fillMaxWidth()
    else if (fitWidth == 0.dp) modifier.wrapContentWidth() else
        modifier.width(fitWidth)

    val heightModifier = if (fillMaxHeight)
        newModifier.height(46.dp)
    else
        newModifier.wrapContentHeight()

    val textStyle = if (pressed)
        MaterialTheme.typography.headlineMedium.copy(
            shadow = Shadow(
                Color.White.copy(alpha = 0.8f),
                offset = Offset(0f, 0f),
                blurRadius = 4f
            ),
            textDecoration = TextDecoration.Underline,
        )
    else MaterialTheme.typography.headlineMedium

    val buttonContent =
        if (isEnabled) Button_Secondary_ON else Button_Secondary_OFF

    Column(
        modifier = heightModifier
            .background(Color.Transparent)
            .clickable(enabled = isEnabled) {
                onClicked()
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = name,
            color = buttonContent,
            fontSize = textSize,
            style = textStyle
        )
        if (showLine) {
            Box(
                modifier = Modifier
                    .height(2.dp)
                    .width(75.dp)
                    .background(Color.White)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewSecondaryButtonComponent() {
        SecondaryButtonComponent(onClicked = { }, name = "Ingresar")
}