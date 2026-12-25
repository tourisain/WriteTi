package com.tourisain.writeti.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.roundToInt

const val WeightRulerMinKg = 20.0
const val WeightRulerMaxKg = 250.0
const val WeightRulerStepKg = 0.1
val WeightRulerItemWidth = 12.dp
const val WeightRulerCount = 2301

fun weightIndexFor(kilograms: Double): Int {
    return ((kilograms - WeightRulerMinKg) / WeightRulerStepKg)
        .roundToInt()
        .coerceIn(0, WeightRulerCount - 1)
}

fun weightForIndex(index: Int): Double {
    return ((WeightRulerMinKg + index.coerceIn(0, WeightRulerCount - 1) * WeightRulerStepKg) * 10.0)
        .roundToInt() / 10.0
}

fun snappedRulerIndex(state: LazyListState, itemWidthPx: Float): Int {
    if (itemWidthPx <= 0f) return 0
    val exact = state.firstVisibleItemIndex + state.firstVisibleItemScrollOffset / itemWidthPx
    return exact.roundToInt().coerceIn(0, WeightRulerCount - 1)
}

@Composable
fun WeightRuler(
    state: LazyListState,
    onCenterChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val itemWidthPx = with(density) { WeightRulerItemWidth.toPx() }
    var lastReported by remember { mutableFloatStateOf(-1f) }

    LaunchedEffect(state, itemWidthPx) {
        snapshotFlow {
            RulerSnapshot(
                index = state.firstVisibleItemIndex,
                offset = state.firstVisibleItemScrollOffset,
                scrolling = state.isScrollInProgress
            )
        }.collect { snapshot ->
            val exact = snapshot.index + snapshot.offset / itemWidthPx
            val nearest = exact.roundToInt().coerceIn(0, WeightRulerCount - 1)
            if (nearest.toFloat() != lastReported) {
                lastReported = nearest.toFloat()
                onCenterChanged(nearest)
            }
            if (!snapshot.scrolling && abs(exact - nearest) > 0.02f) {
                state.animateScrollToItem(nearest)
            }
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(88.dp)
    ) {
        val sidePadding = ((maxWidth - WeightRulerItemWidth) / 2f).coerceAtLeast(0.dp)

        LazyRow(
            state = state,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = sidePadding),
            flingBehavior = rememberSnapFlingBehavior(lazyListState = state)
        ) {
            items(
                count = WeightRulerCount,
                key = { it }
            ) { index ->
                RulerTick(index)
            }
        }

        // Quiet fades so the scale dissolves into the sheet instead of ending abruptly.
        Box(
            Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .width(46.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(SheetIvory, SheetIvory.copy(alpha = 0f))
                    )
                )
        )
        Box(
            Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(46.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(SheetIvory.copy(alpha = 0f), SheetIvory)
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .width(1.4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .width(1.4.dp)
                    .height(35.dp)
                    .background(Ink)
            )
        }
    }
}

@Composable
private fun RulerTick(index: Int) {
    val isMajor = index % 10 == 0
    val isMedium = index % 5 == 0
    val label = if (isMajor) (WeightRulerMinKg + index * WeightRulerStepKg).roundToInt().toString() else ""

    Column(
        modifier = Modifier
            .width(WeightRulerItemWidth)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.height(24.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            if (isMajor) {
                BasicText(label, style = T.rulerLabel)
            }
        }
        Spacer(Modifier.weight(1f))
        Box(
            Modifier
                .width(if (isMajor) 1.0.dp else 0.7.dp)
                .height(if (isMajor) 27.dp else if (isMedium) 15.dp else 8.dp)
                .background(
                    if (isMajor) Ink.copy(alpha = 0.52f)
                    else Ink.copy(alpha = 0.17f)
                )
        )
        Spacer(Modifier.height(1.dp))
    }
}

private data class RulerSnapshot(
    val index: Int,
    val offset: Int,
    val scrolling: Boolean
)
