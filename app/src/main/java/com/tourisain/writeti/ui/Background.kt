package com.tourisain.writeti.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.imageResource
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.tourisain.writeti.R

@Composable
private fun rememberGrainBrush(): ShaderBrush {
    val grain = ImageBitmap.imageResource(R.drawable.paper_grain)
    return remember(grain) {
        ShaderBrush(ImageShader(grain, TileMode.Repeated, TileMode.Repeated))
    }
}

@Composable
fun LimestoneBackground(
    backdrop: LayerBackdrop,
    modifier: Modifier = Modifier
) {
    val grain = rememberGrainBrush()
    Box(
        modifier = modifier
            .fillMaxSize()
            .layerBackdrop(backdrop)
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(Limestone)
            drawRect(
                Brush.verticalGradient(
                    colors = listOf(
                        LimestoneLight,
                        Limestone,
                        LimestoneDeep
                    ),
                    startY = 0f,
                    endY = size.height
                )
            )

            // A soft, oversized light from the upper left, like daylight on stone.
            val lightCenter = Offset(size.width * 0.08f, size.height * 0.13f)
            val lightRadius = size.width * 1.05f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.72f),
                        Color.White.copy(alpha = 0.16f),
                        Color.White.copy(alpha = 0f)
                    ),
                    center = lightCenter,
                    radius = lightRadius
                ),
                radius = lightRadius,
                center = lightCenter
            )

            // Warm shadow pooling at the lower right.
            val shadeCenter = Offset(size.width * 0.95f, size.height * 0.62f)
            val shadeRadius = size.width * 0.72f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF8A7F6B).copy(alpha = 0.13f),
                        Color(0xFF8A7F6B).copy(alpha = 0.04f),
                        Color(0xFF8A7F6B).copy(alpha = 0f)
                    ),
                    center = shadeCenter,
                    radius = shadeRadius
                ),
                radius = shadeRadius,
                center = shadeCenter
            )

            // Very quiet bottom warmth.
            val bottomCenter = Offset(size.width * 0.18f, size.height * 0.98f)
            val bottomRadius = size.width * 0.85f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFCFC5B2).copy(alpha = 0.16f),
                        Color(0xFFCFC5B2).copy(alpha = 0f)
                    ),
                    center = bottomCenter,
                    radius = bottomRadius
                ),
                radius = bottomRadius,
                center = bottomCenter
            )

            drawRect(brush = grain, alpha = 0.26f)
        }
    }
}

@Composable
fun PanelSurface(
    backdrop: LayerBackdrop,
    shape: Shape,
    modifier: Modifier = Modifier,
    tint: Color = SheetIvory
) {
    val grain = rememberGrainBrush()
    Box(
        modifier = modifier
            .clip(shape)
            .background(tint)
            .layerBackdrop(backdrop)
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.55f),
                        Color.White.copy(alpha = 0.12f),
                        Color.Transparent
                    ),
                    startY = 0f,
                    endY = size.height * 0.8f
                )
            )
            drawRect(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color(0xFF7E7462).copy(alpha = 0.055f)
                    ),
                    startY = size.height * 0.58f,
                    endY = size.height
                )
            )
            drawRect(brush = grain, alpha = 0.18f)
        }
    }
}
