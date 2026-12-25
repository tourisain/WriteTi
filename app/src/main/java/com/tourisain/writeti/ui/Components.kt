package com.tourisain.writeti.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.LayerBackdrop

@Composable
fun Overline(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Secondary
) {
    BasicText(
        text = text,
        modifier = modifier,
        style = T.section.copy(color = color)
    )
}

@Composable
fun Hairline(
    modifier: Modifier = Modifier,
    color: Color = Hairline
) {
    Box(
        modifier = modifier
            .height(0.6.dp)
            .background(color)
    )
}

@Composable
fun TopBar(
    backdrop: LayerBackdrop,
    actionDescription: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
    action: @Composable () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth().height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.height(44.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            BasicText("WriteTi", style = T.brand)
        }
        Spacer(Modifier.weight(1f))
        GlassCircle(
            backdrop = backdrop,
            onClick = onAction,
            size = 44.dp,
            contentDescription = actionDescription
        ) {
            action()
        }
    }
}

@Composable
fun SectionHeader(
    label: String,
    trailing: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Overline(label)
        if (trailing != null) {
            BasicText(
                text = trailing,
                style = T.micro
            )
        }
    }
}

@Composable
fun TinyRule(
    modifier: Modifier = Modifier,
    width: Dp = 18.dp
) {
    Box(
        modifier = modifier
            .width(width)
            .height(0.6.dp)
            .background(Color.Black.copy(alpha = 0.18f))
    )
}
