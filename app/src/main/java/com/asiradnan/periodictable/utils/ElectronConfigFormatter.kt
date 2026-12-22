package com.asiradnan.periodictable.utils

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

private val SUBSHELL_REGEX = Regex("(\\d+[spdf])(\\d+)")

fun formatElectronConfiguration(
    config: String,
    superscriptFontSize: TextUnit = 10.sp
): AnnotatedString = buildAnnotatedString {
    var lastIndex = 0
    for (match in SUBSHELL_REGEX.findAll(config)) {
        if (match.range.first > lastIndex) {
            append(config.substring(lastIndex, match.range.first))
        }
        append(match.groupValues[1])
        withStyle(
            SpanStyle(
                baselineShift = BaselineShift.Superscript,
                fontSize = superscriptFontSize
            )
        ) {
            append(match.groupValues[2])
        }
        lastIndex = match.range.last + 1
    }
    if (lastIndex < config.length) {
        append(config.substring(lastIndex))
    }
}
