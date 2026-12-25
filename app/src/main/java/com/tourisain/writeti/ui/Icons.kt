package com.tourisain.writeti.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun SlidersIcon(
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 18.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = 1.35.dp.toPx()
        val knobR = 2.35.dp.toPx()
        val gap = knobR + 1.1.dp.toPx()
        val rows = listOf(0.22f to 0.68f, 0.5f to 0.34f, 0.78f to 0.61f)
        rows.forEach { (yf, xf) ->
            val y = h * yf
            val x = w * xf
            drawLine(color, Offset(0f, y), Offset((x - gap).coerceAtLeast(0f), y), sw, StrokeCap.Round)
            drawLine(color, Offset((x + gap).coerceAtMost(w), y), Offset(w, y), sw, StrokeCap.Round)
            drawCircle(color, knobR, Offset(x, y), style = Stroke(sw))
        }
    }
}

@Composable
fun PlusIcon(
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 14.dp,
    strokeWidth: Dp = 1.35.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = (strokeWidth / 2).toPx()
        drawLine(color, Offset(s, h / 2), Offset(w - s, h / 2), strokeWidth.toPx(), StrokeCap.Round)
        drawLine(color, Offset(w / 2, s), Offset(w / 2, h - s), strokeWidth.toPx(), StrokeCap.Round)
    }
}

@Composable
fun MinusIcon(
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 14.dp,
    strokeWidth: Dp = 1.35.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = (strokeWidth / 2).toPx()
        drawLine(color, Offset(s, h / 2), Offset(w - s, h / 2), strokeWidth.toPx(), StrokeCap.Round)
    }
}

@Composable
fun CloseIcon(
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 13.dp,
    strokeWidth: Dp = 1.3.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = 1.2.dp.toPx()
        val sw = strokeWidth.toPx()
        drawLine(color, Offset(s, s), Offset(w - s, h - s), sw, StrokeCap.Round)
        drawLine(color, Offset(w - s, s), Offset(s, h - s), sw, StrokeCap.Round)
    }
}

@Composable
fun ChevronIcon(
    direction: Int,
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 12.dp,
    strokeWidth: Dp = 1.3.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = strokeWidth.toPx()
        val xInset = w * 0.28f
        val path = Path().apply {
            if (direction < 0) {
                moveTo(w - xInset, h * 0.18f)
                lineTo(xInset, h * 0.5f)
                lineTo(w - xInset, h * 0.82f)
            } else {
                moveTo(xInset, h * 0.18f)
                lineTo(w - xInset, h * 0.5f)
                lineTo(xInset, h * 0.82f)
            }
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}
