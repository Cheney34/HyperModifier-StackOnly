/*
 * New file added for the HyperModifier "stack-only" build on 2026-11-18.
 * Upstream base: HyperModifier v1.6.0 (https://github.com/AritxOnly/HyperModifier).
 * This file is distributed under the GNU General Public License v3.0; see LICENSE.
 */
package com.aritxonly.myhypermodifier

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
import androidx.compose.ui.unit.dp

/**
 * Minimal settings screen for the stack-only build: only the Android widget stacking switch.
 * All other feature pages of the upstream module are intentionally not exposed here.
 */
@Composable
fun StackOnlySettingsPage(
    settings: ModifierSettings,
    onUpdate: (ModifierSettings) -> Unit,
) {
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
        }
    }
}
