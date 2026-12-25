package com.tourisain.writeti.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourisain.writeti.BuildConfig
import com.tourisain.writeti.data.WeightStore
import com.kyant.backdrop.backdrops.LayerBackdrop

@Composable
fun SettingsScreen(
    store: WeightStore,
    backdrop: LayerBackdrop,
    onClose: () -> Unit,
    onClearRequest: () -> Unit
) {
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
                actionDescription = "关闭设置",
                onAction = onClose,
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                CloseIcon(size = 12.dp)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(Modifier.height(24.dp))
                Overline("SETTINGS")
                Spacer(Modifier.height(8.dp))
                BasicText("设置", style = T.title)

                Spacer(Modifier.height(30.dp))
                Overline("DATA")
                Spacer(Modifier.height(12.dp))
                BasicText(
                    "所有体重数据仅保存在这台设备上，不会上传到任何服务器。",
                    style = T.body
                )
                Spacer(Modifier.height(14.dp))
                BasicText(
                    "当前共 ${store.entries.size} 次记录",
                    style = T.small.copy(color = Tertiary)
                )
                Spacer(Modifier.height(18.dp))
                GlassPill(
                    backdrop = backdrop,
                    onClick = onClearRequest,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = store.entries.isNotEmpty(),
                    contentDescription = "清空所有记录"
                ) {
                    BasicText(
                        if (store.entries.isEmpty()) "暂无记录" else "清空所有记录",
                        style = T.button.copy(
                            color = if (store.entries.isEmpty()) Tertiary else Ink
                        )
                    )
                }

                Spacer(Modifier.height(36.dp))
                Hairline()
                Spacer(Modifier.height(24.dp))

                Overline("ABOUT")
                Spacer(Modifier.height(10.dp))
                BasicText("WriteTi", style = T.brand.copy(fontSize = 22.sp))
                Spacer(Modifier.height(4.dp))
                BasicText("版本 ${BuildConfig.VERSION_NAME}", style = T.micro)
                Spacer(Modifier.height(16.dp))
                BasicText(
                    "以极简，记录每一次改变。",
                    style = T.small.copy(color = Tertiary)
                )

                Spacer(Modifier.height(22.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    BasicText("开发者", style = T.micro.copy(color = Tertiary))
                    BasicText(
                        "tourisain@163.com",
                        style = T.small.copy(fontFamily = SansFont, color = Secondary)
                    )
                }

                Spacer(Modifier.weight(1f))

                BasicText(
                    "TOURISAIN",
                    modifier = Modifier.fillMaxWidth(),
                    style = T.overline.copy(
                        fontSize = 8.5.sp,
                        letterSpacing = 2.6.sp,
                        color = Tertiary.copy(alpha = 0.72f),
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(Modifier.height(22.dp))
            }
        }
    }
}
