package com.chosik.project.designsystem.button

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


enum class SizeButton(val height: Dp) {
    REGULAR(46.dp), MEDIUM(40.dp),SMALL(28.dp)
}

enum class TypeButton {
    DEFAULT, ICON
}

enum class SizeIconButton(val size:Dp){
    REGULAR(52.dp), MEDIUM(48.dp),SMALL(28.dp)
}