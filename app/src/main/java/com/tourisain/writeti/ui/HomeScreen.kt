package com.tourisain.writeti.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.tourisain.writeti.data.WeightEntry
import com.tourisain.writeti.data.WeightStore
import com.tourisain.writeti.util.compactDate
import com.tourisain.writeti.util.formatDelta
import com.tourisain.writeti.util.formatWeight
import com.tourisain.writeti.util.fullCaption
import com.tourisain.writeti.util.weekdayZh
import com.kyant.backdrop.backdrops.LayerBackdrop
import java.time.LocalDate

@Composable
fun HomeScreen(
    store: WeightStore,
    backdrop: LayerBackdrop,
    listState: LazyListState,
    onOpenSettings: () -> Unit,
    onAdd: () -> Unit,
    onEdit: (LocalDate) -> Unit
) {
    val entries = store.entries
    val today = LocalDate.now()
    val latest = entries.lastOrNull()
    val previous = latest?.let { store.previousTo(it) }
    val todayEntry = store.todayEntry()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .statusBarsPadding()
        ) {
            TopBar(
                backdrop = backdrop,
                actionDescription = "设置",
                onAction = onOpenSettings,
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                SlidersIcon(size = 17.dp)
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(
                    start = 24.dp,
                    end = 24.dp,
                    top = 0.dp,
                    bottom = 40.dp
                )
            ) {
                item(key = "hero") {
                    Hero(
                        latest = latest,
                        previous = previous,
                        today = today,
                        todayEntry = todayEntry,
                        onAdd = onAdd,
                        backdrop = backdrop
                    )
                }

                if (entries.size >= 2) {
                    item(key = "trend") {
                        TrendSection(
                            weights = entries.takeLast(14).map { it.kilograms },
                            modifier = Modifier.padding(top = 42.dp)
                        )
                    }
                }

                if (entries.isNotEmpty()) {
                    item(key = "history-header") {
                        Column(Modifier.padding(top = 40.dp)) {
                            SectionHeader(
                                label = "HISTORY",
                                trailing = "${entries.size} 次记录"
                            )
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                    items(
                        items = entries.asReversed(),
                        key = { it.date.toEpochDay() }
                    ) { entry ->
                        HistoryRow(
                            entry = entry,
                            today = today,
                            onClick = { onEdit(entry.date) }
                        )
                    }
                    item(key = "history-end") {
                        Hairline(Modifier.padding(top = 0.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun Hero(
    latest: WeightEntry?,
    previous: WeightEntry?,
    today: LocalDate,
    todayEntry: WeightEntry?,
    onAdd: () -> Unit,
    backdrop: LayerBackdrop
) {
    val overline = if (latest == null || latest.date == today) "TODAY" else "LATEST"
    val dateText = (latest?.date ?: today).fullCaption()
    val weightText = latest?.let { formatWeight(it.kilograms) } ?: "—"
    val deltaText = when {
        latest == null -> "还没有记录"
        previous == null -> "首次记录"
        else -> "较上次  ${formatDelta(latest.kilograms - previous.kilograms)} kg"
    }
    val addLabel = when {
        latest == null -> "记录体重"
        todayEntry != null -> "更新今日体重"
        else -> "记录今日体重"
    }

    Column(Modifier.padding(top = 30.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Overline(overline)
            Spacer(Modifier.weight(1f))
            BasicText(dateText, style = T.micro)
        }

        Spacer(Modifier.height(13.dp))

        Row(verticalAlignment = Alignment.Bottom) {
            BasicText(
                text = weightText,
                style = if (latest == null) T.heroEmpty else T.hero,
                maxLines = 1
            )
            Spacer(Modifier.width(7.dp))
            BasicText(
                text = "kg",
                modifier = Modifier.padding(bottom = 18.dp),
                style = T.unit
            )
        }

        Spacer(Modifier.height(11.dp))
        BasicText(deltaText, style = T.small)

        Spacer(Modifier.height(28.dp))
        GlassPill(
            backdrop = backdrop,
            onClick = onAdd,
            modifier = Modifier.fillMaxWidth(),
            contentDescription = addLabel
        ) {
            PlusIcon(size = 13.dp)
            Spacer(Modifier.width(9.dp))
            BasicText(addLabel, style = T.button)
        }

        if (latest == null) {
            Spacer(Modifier.height(17.dp))
            BasicText("从今天开始。", style = T.small.copy(color = Tertiary))
        }
    }
}

@Composable
private fun TrendSection(
    weights: List<Double>,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxWidth()) {
        SectionHeader(
            label = "TREND",
            trailing = "近 ${weights.size} 次"
        )
        Spacer(Modifier.height(14.dp))
        TrendChart(
            weights = weights,
            modifier = Modifier.semantics {
                contentDescription = "最近 ${weights.size} 次体重变化趋势"
            }
        )
    }
}

@Composable
private fun HistoryRow(
    entry: WeightEntry,
    today: LocalDate,
    onClick: () -> Unit
) {
    val dayHint = if (entry.date == today) " · 今天" else ""
    val description = "${entry.date.monthValue}月${entry.date.dayOfMonth}日，${formatWeight(entry.kilograms)} 公斤，轻触编辑"

    Column {
        Hairline()
        Pressable(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = description },
            shape = RoundedCornerShape(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    BasicText(entry.date.compactDate(), style = T.listDate)
                    Spacer(Modifier.height(2.dp))
                    BasicText(
                        entry.date.weekdayZh() + dayHint,
                        style = T.micro
                    )
                }
                Row(verticalAlignment = Alignment.Bottom) {
                    BasicText(formatWeight(entry.kilograms), style = T.listWeight)
                    Spacer(Modifier.width(3.dp))
                    BasicText(
                        "kg",
                        modifier = Modifier.padding(bottom = 2.dp),
                        style = T.unitMicro
                    )
                }
            }
        }
    }
}
