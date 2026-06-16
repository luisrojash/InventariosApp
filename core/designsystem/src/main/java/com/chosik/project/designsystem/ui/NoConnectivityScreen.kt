package com.chosik.project.designsystem.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import com.chosik.project.designsystem.R
import com.chosik.project.designsystem.SeparatorVerticalComponent
import com.chosik.project.designsystem.button.PrimaryButtonComponent
import com.chosik.project.designsystem.button.SizeButton
import com.chosik.project.designsystem.theme.Button_Secondary_ON


@Composable
fun NoConnectivityScreen(
    tryAgain: () -> Unit,
    goToSettings: () -> Unit,
    textSecondaryButton: String = stringResource(id = R.string.button_settings_description_no_connectivity_screen),
    showSecondaryButton: Boolean = true
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_screen), contentDescription = null,
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.FillWidth
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_no_connectivity),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "NoConnectivity Image" }
            )
            SeparatorVerticalComponent(height = 40.dp)
            Text(
                text = stringResource(id = R.string.title_no_connectivity_screen),
                style = TextStyle(
                    color = Button_Secondary_ON,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            )
            SeparatorVerticalComponent(height = 9.dp)
            Text(
                modifier = Modifier.padding(start = 26.dp, end = 26.dp),
                text = stringResource(id = R.string.subtitle_no_connectivity_screen),
                style = TextStyle(
                    color = Button_Secondary_ON,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            )
            SeparatorVerticalComponent(height = 42.dp)
            PrimaryButtonComponent(
                sizeButton = SizeButton.REGULAR,
                modifier = Modifier.width(200.dp),
                fillMaxWidth = true,
                onClicked = tryAgain,
                name = "Entendido"
            )
            SeparatorVerticalComponent(height = 8.dp)
            /* if (showSecondaryButton) {
                 SecondaryButtonComponent(
                     onClicked = goToSettings,
                     name = textSecondaryButton
                 )
             }*/

        }
    }
}

@Preview
@Composable
fun PreviewNoConnectivityScreen() {
    NoConnectivityScreen({}, {})
}