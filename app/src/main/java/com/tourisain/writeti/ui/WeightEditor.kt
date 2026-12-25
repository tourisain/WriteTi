package com.tourisain.writeti.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourisain.writeti.data.WeightStore
import com.tourisain.writeti.util.editorCaption
import com.tourisain.writeti.util.formatWeight
import com.kyant.backdrop.backdrops.LayerBackdrop
import kotlinx.coroutines.launch
import java.time.LocalDate

private val MinSelectableDate = LocalDate.of(2000, 1, 1)

@Composable
fun WeightEditorSheet(
    initialDate: LocalDate,
    store: WeightStore,
    backdrop: LayerBackdrop,
    onClose: () -> Unit,
    onSave: (LocalDate, Double) -> Unit
) {
    val today = remember { LocalDate.now() }
    var selectedDate by remember(initialDate) { mutableStateOf(initialDate) }
    val existing = store.entryFor(selectedDate)
    val fallbackWeight = remember(initialDate) {
        store.entries.lastOrNull()?.kilograms ?: 60.0
    }
    val initialWeight = remember(initialDate) {
        store.entryFor(initialDate)?.kilograms ?: fallbackWeight
    }
    val initialIndex = remember(initialWeight) { weightIndexFor(initialWeight) }
    val rulerState = rememberLazyListState(initialFirstVisibleItemIndex = initialIndex)
    var centerIndex by remember { mutableIntStateOf(initialIndex) }
    val weight = weightForIndex(centerIndex)
    val haptics = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val itemWidthPx = with(LocalDensity.current) { WeightRulerItemWidth.toPx() }
    val panelShape: Shape = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)

    LaunchedEffect(selectedDate) {
        val saved = store.entryFor(selectedDate)
        if (saved != null) {
            rulerState.animateScrollToItem(weightIndexFor(saved.kilograms))
        }
    }

    fun chooseDate(next: LocalDate) {
        if (next.isBefore(MinSelectableDate) || next.isAfter(today)) return
        if (next != selectedDate) {
            selectedDate = next
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    fun step(delta: Int) {
        val target = (centerIndex + delta).coerceIn(0, WeightRulerCount - 1)
        if (target == centerIndex) return
        scope.launch { rulerState.animateScrollToItem(target) }
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }

    fun save() {
        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        onSave(selectedDate, weightForIndex(centerIndex))
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 560.dp)
                .pointerInput(Unit) { detectTapGestures { } }
        ) {
            PanelSurface(
                backdrop = backdrop,
                shape = panelShape,
                modifier = Modifier.matchParentSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .width(36.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(Ink.copy(alpha = 0.16f))
                )

                Spacer(Modifier.height(19.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Overline(if (existing != null) "EDIT ENTRY" else "NEW ENTRY")
                        Spacer(Modifier.height(4.dp))
                        BasicText(
                            if (existing != null) "更新体重" else "记录体重",
                            style = T.title.copy(fontSize = 24.sp)
                        )
                    }
                    GlassCircle(
                        backdrop = backdrop,
                        onClick = onClose,
                        size = 36.dp,
                        contentDescription = "关闭"
                    ) {
                        CloseIcon(size = 12.dp)
                    }
                }

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    GlassCircle(
                        backdrop = backdrop,
                        onClick = { chooseDate(selectedDate.minusDays(1)) },
                        enabled = selectedDate.isAfter(MinSelectableDate),
                        size = 32.dp,
                        contentDescription = "前一天"
                    ) {
                        ChevronIcon(direction = -1, size = 10.dp)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        BasicText(
                            selectedDate.editorCaption(today),
                            style = T.small.copy(color = Ink, fontSize = 12.sp)
                        )
                    }
                    GlassCircle(
                        backdrop = backdrop,
                        onClick = { chooseDate(selectedDate.plusDays(1)) },
                        enabled = selectedDate.isBefore(today),
                        size = 32.dp,
                        contentDescription = "后一天"
                    ) {
                        ChevronIcon(direction = 1, size = 10.dp)
                    }
                }

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GlassCircle(
                        backdrop = backdrop,
                        onClick = { step(-1) },
                        size = 50.dp,
                        contentDescription = "减少 0.1 千克"
                    ) {
                        MinusIcon(size = 14.dp)
                    }
                    Spacer(Modifier.weight(1f))
                    Row(verticalAlignment = Alignment.Bottom) {
                        BasicText(
                            formatWeight(weight),
                            style = T.sheetValue,
                            maxLines = 1
                        )
                        Spacer(Modifier.width(5.dp))
                        BasicText(
                            "kg",
                            modifier = Modifier.padding(bottom = 11.dp),
                            style = T.unit
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    GlassCircle(
                        backdrop = backdrop,
                        onClick = { step(1) },
                        size = 50.dp,
                        contentDescription = "增加 0.1 千克"
                    ) {
                        PlusIcon(size = 14.dp)
                    }
                }

                Spacer(Modifier.height(2.dp))

                WeightRuler(
                    state = rulerState,
                    onCenterChanged = { centerIndex = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                GlassPill(
                    backdrop = backdrop,
                    onClick = { save() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    height = 54.dp,
                    contentDescription = if (existing != null) "更新体重" else "保存体重"
                ) {
                    BasicText(if (existing != null) "更新" else "保存", style = T.button)
                }

                Spacer(Modifier.height(24.dp))
            }

            Box(
                Modifier
                    .matchParentSize()
                    .border(0.6.dp, Hairline, panelShape)
            )
        }
    }
}

private val CircleShape = RoundedCornerShape(percent = 50)
