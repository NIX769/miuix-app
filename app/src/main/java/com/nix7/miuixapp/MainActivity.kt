package com.nix7.miuixapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Settings
import top.yukonga.miuix.kmp.icon.symbol.VerticalSplit
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.symbol.toImageVector
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

/** 六色强调色（与 githup-miuix 的「设置 → 外观」同一套） */
private val ACCENTS = listOf(
    "蓝色" to Color(0xFF3482FF),
    "绿色" to Color(0xFF34C759),
    "橙色" to Color(0xFFFF7A1A),
    "紫色" to Color(0xFF8B5CF6),
    "粉色" to Color(0xFFFF5C9D),
    "青色" to Color(0xFF00B8D9),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

@Composable
fun App() {
    val ctx = LocalContext.current
    val sp = remember { ctx.getSharedPreferences("miuix_cfg", Context.MODE_PRIVATE) }
    var followSystem by remember { mutableStateOf(sp.getBoolean("follow", true)) }
    var dark by remember { mutableStateOf(sp.getBoolean("dark", false)) }
    var accentIdx by remember { mutableIntStateOf(sp.getInt("accent", 0)) }

    /* 深色三态：跟随系统 / 强制深 / 强制浅；强调色 = ThemeController 的 keyColor */
    val mode = when {
        followSystem -> ColorSchemeMode.MonetSystem
        dark -> ColorSchemeMode.MonetDark
        else -> ColorSchemeMode.MonetLight
    }
    val controller = remember(mode, accentIdx) {
        ThemeController(mode, keyColor = ACCENTS[accentIdx].second)
    }

    MiuixTheme(controller = controller) {
        var tab by remember { mutableIntStateOf(0) }
        Scaffold(
            topBar = {
                SmallTopAppBar(title = if (tab == 0) "MIUIX 骨架" else "设置")
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = tab == 0,
                        onClick = { tab = 0 },
                        icon = MiuixIcons.Symbol.VerticalSplit.toImageVector(),
                        label = "首页",
                    )
                    NavigationBarItem(
                        selected = tab == 1,
                        onClick = { tab = 1 },
                        icon = MiuixIcons.Symbol.Settings.toImageVector(),
                        label = "设置",
                    )
                }
            },
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
            ) {
                when (tab) {
                    0 -> HomeTab()
                    1 -> SettingsTab(
                        followSystem = followSystem,
                        dark = dark,
                        accentIdx = accentIdx,
                        onFollow = {
                            followSystem = it
                            sp.edit().putBoolean("follow", it).apply()
                        },
                        onDark = {
                            dark = it
                            sp.edit().putBoolean("dark", it).apply()
                        },
                        onAccent = {
                            accentIdx = it
                            sp.edit().putInt("accent", it).apply()
                        },
                    )
                }
            }
        }
    }
}

@Composable
fun HomeTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SmallTitle(text = "欢迎")
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("这是基于官方 compose-miuix-ui 组件库的骨架工程。")
                Text("界面全是原生 Compose + MIUIX 组件，不是 WebView 套壳。")
                Button(onClick = {}) { Text("示例按钮") }
            }
        }
    }
}

@Composable
fun SettingsTab(
    followSystem: Boolean,
    dark: Boolean,
    accentIdx: Int,
    onFollow: (Boolean) -> Unit,
    onDark: (Boolean) -> Unit,
    onAccent: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SmallTitle(text = "外观")
        Card {
            SwitchPreference(
                title = "跟随系统深色",
                summary = "开关时按系统的深浅色走",
                checked = followSystem,
                onCheckedChange = onFollow,
            )
            SwitchPreference(
                title = "深色模式",
                summary = "关闭「跟随系统」后才生效",
                checked = dark,
                onCheckedChange = onDark,
                enabled = !followSystem,
            )
        }

        SmallTitle(text = "强调色")
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("当前：${ACCENTS[accentIdx].first}")
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ACCENTS.forEachIndexed { i, (_, c) ->
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(c)
                                .then(
                                    if (i == accentIdx) Modifier.border(2.5.dp, MiuixTheme.colorScheme.onSurface, CircleShape)
                                    else Modifier
                                )
                                .clickable { onAccent(i) },
                        )
                    }
                }
            }
        }
    }
}
