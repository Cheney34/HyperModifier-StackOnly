/*
 * New file added for the HyperModifier "stack-only" build on 2026-11-18;
 * contributor credits added 2026-12-03.
 * Upstream base: HyperModifier v1.6.0 (https://github.com/AritxOnly/HyperModifier).
 * This file is distributed under the GNU General Public License v3.0; see LICENSE.
 */
package com.aritxonly.myhypermodifier

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

/**
 * Minimal settings screen for the stack-only build: only the Android widget stacking switch,
 * plus a credits section listing the upstream authors and contributors.
 */
@Composable
fun StackOnlySettingsPage(
    settings: ModifierSettings,
    onUpdate: (ModifierSettings) -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 28.dp),
        ) {
            Text(
                text = "HyperModifier（精简版）",
                style = MaterialTheme.typography.headlineSmall,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "本版本仅保留「允许安卓小组件堆叠」功能。",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(28.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "允许安卓小组件堆叠",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "将安卓小组件加入系统桌面的堆叠。需「桌面」与「智能助理」作用域；重启桌面/系统界面后生效，关闭前请先把已堆叠的小组件移出。",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                Spacer(Modifier.width(16.dp))
                Switch(
                    checked = settings.androidWidgetStackEnabled,
                    onCheckedChange = { onUpdate(settings.copy(androidWidgetStackEnabled = it)) },
                )
            }

            Spacer(Modifier.height(40.dp))
            Text(
                text = "致谢",
                style = MaterialTheme.typography.titleMedium,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "本精简版基于 AritxOnly/HyperModifier v1.6.0 修改。感谢上游作者与贡献者：",
                style = MaterialTheme.typography.bodySmall,
            )
            Spacer(Modifier.height(8.dp))
            listOf(
                "AritxOnly" to "上游作者 · 维护者",
                "TerryMifan0406" to "代码贡献",
                "zzzsw7" to "代码贡献",
            ).forEach { (name, role) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button, onClickLabel = "打开 $name 的 GitHub 主页") {
                            runCatching { uriHandler.openUri("https://github.com/$name") }
                        }
                        .padding(vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, style = MaterialTheme.typography.bodyLarge)
                        Spacer(Modifier.height(2.dp))
                        Text(role, style = MaterialTheme.typography.bodySmall)
                    }
                    Text("GitHub", style = MaterialTheme.typography.labelMedium)
                }
            }
            Spacer(Modifier.height(20.dp))
            Text(
                text = "上游项目：https://github.com/AritxOnly/HyperModifier",
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}
