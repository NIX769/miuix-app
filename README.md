# miuix-app

基于官方 Compose 组件库 [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)（`top.yukonga.miuix.kmp`，v0.9.5-rc06）的 **MIUIX 原生骨架工程** —— 全部界面是 Compose + MIUIX 组件，不是 WebView 套壳。给后续项目（比如计划中的第三方抖音）当底座直接往上搭。

**已实现**
- `MiuixTheme` + `ThemeController` 主题层：深色模式（跟随系统 / 强制深 / 强制浅）、**六色强调色**（keyColor 种子换色），选择持久化 SharedPreferences
- `Scaffold` + `SmallTopAppBar` + `NavigationBar` 双 tab（首页 / 设置）
- 设置页：`SwitchPreference` 开关组、强调色色块选择行
- Actions 手动触发出包：`apk/miuix-app-v1.0.apk`

**技术栈**：Kotlin 2.5.0 · Compose Multiplatform 1.13（经 miuix）· AGP 8.7.3 · minSdk 24 / targetSdk 35
