package com.tourisain.writeti

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.tourisain.writeti.data.WeightStore
import com.tourisain.writeti.ui.ConfirmDialog
import com.tourisain.writeti.ui.HomeScreen
import com.tourisain.writeti.ui.LimestoneBackground
import com.tourisain.writeti.ui.SettingsScreen
import com.tourisain.writeti.ui.WeightEditorSheet
import java.time.LocalDate

@Composable
fun WriteTiApp() {
    val context = LocalContext.current
    val store = remember { WeightStore(context) }
    val mainBackdrop = rememberLayerBackdrop()
    val sheetBackdrop = rememberLayerBackdrop()
    val dialogBackdrop = rememberLayerBackdrop()
    val listState = rememberLazyListState()

    var showSettings by rememberSaveable { mutableStateOf(false) }
    var editorVisible by remember { mutableStateOf(false) }
    var editorDate by remember { mutableStateOf(LocalDate.now()) }
    var editorSession by remember { mutableIntStateOf(0) }
    var showClearConfirm by remember { mutableStateOf(false) }

    fun openEditor(date: LocalDate) {
        editorDate = date
        editorSession += 1
        editorVisible = true
    }

    BackHandler(enabled = editorVisible || showClearConfirm || showSettings) {
        when {
            editorVisible -> editorVisible = false
            showClearConfirm -> showClearConfirm = false
            showSettings -> showSettings = false
        }
    }

    Box(Modifier.fillMaxSize()) {
        LimestoneBackground(backdrop = mainBackdrop)

        Crossfade(
            targetState = showSettings,
            animationSpec = tween(durationMillis = 260),
            label = "mainSettings"
        ) { settingsVisible ->
            if (settingsVisible) {
                SettingsScreen(
                    store = store,
                    backdrop = mainBackdrop,
                    onClose = {
                        showClearConfirm = false
                        showSettings = false
                    },
                    onClearRequest = { showClearConfirm = true }
                )
            } else {
                HomeScreen(
                    store = store,
                    backdrop = mainBackdrop,
                    listState = listState,
                    onOpenSettings = { showSettings = true },
                    onAdd = { openEditor(LocalDate.now()) },
                    onEdit = { date -> openEditor(date) }
                )
            }
        }

        AnimatedVisibility(
            visible = editorVisible,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(160))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.18f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { editorVisible = false }
                    )
            )
        }

        AnimatedVisibility(
            visible = editorVisible,
            enter = slideInVertically(
                initialOffsetY = { height -> height },
                animationSpec = tween(durationMillis = 420)
            ) + fadeIn(tween(220)),
            exit = slideOutVertically(
                targetOffsetY = { height -> height },
                animationSpec = tween(durationMillis = 280)
            ) + fadeOut(tween(160)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            key(editorSession) {
                WeightEditorSheet(
                    initialDate = editorDate,
                    store = store,
                    backdrop = sheetBackdrop,
                    onClose = { editorVisible = false },
                    onSave = { date, kilograms ->
                        store.put(date, kilograms)
                        editorVisible = false
                    }
                )
            }
        }

        if (showClearConfirm) {
            ConfirmDialog(
                backdrop = dialogBackdrop,
                title = "清空所有记录？",
                body = "所有体重数据都会从此设备删除，且无法恢复。",
                confirmLabel = "清空",
                onConfirm = {
                    store.clear()
                    showClearConfirm = false
                },
                onDismiss = { showClearConfirm = false }
            )
        }
    }
}
