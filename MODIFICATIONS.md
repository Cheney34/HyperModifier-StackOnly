# 修改声明 / Statement of Modification

本源码树是 **HyperModifier v1.6.0** 的**修改版本**，用于构建只保留「允许安卓小组件堆叠」功能的精简版 APK。

| 项目 | 内容 |
| --- | --- |
| 上游项目 | HyperModifier — <https://github.com/AritxOnly/HyperModifier> |
| 上游版本 | v1.6.0（tag `v1.6.0`，源码包 `HyperModifier-v1.6.0.zip`） |
| 修改内容 | 见下方「修改文件清单」 |
| 修改日期 | 主功能裁剪：2026-11-17；设置界面精简与首次发布构建：2026-11-18；修改声明与分发包整理：2026-11-27；致谢（上游贡献者名单）与 README 精简：2026-12-03 |
| 许可证 | GNU General Public License v3.0（全文见 `LICENSE`） |
| 上游与本文档的关系 | 本文档为修改声明，不改变上游的版权归属；上游版权与第三方许可见 `LICENSE`、`THIRD_PARTY_NOTICES.md` |

依据 GPLv3 第 5(a) 条「必须带有醒目的声明说明你修改过它，并给出相应日期」，以下列出被修改/新增的文件。

## 修改文件清单

1. `app/src/main/java/com/aritxonly/myhypermodifier/runtime/MyHyperModifier.java`
   - 新增常量 `private static final boolean STACK_ONLY = true;`。
   - 在 `onPackageLoaded(...)` 与 `onPackageReady(...)` 开头加入 `STACK_ONLY` 早返回分支：仅当进程包名为 `com.android.systemui` 时执行
     `getRemotePreferences("modifier_settings")`、`ModuleSettings.setRemotePreferences(...)`、
     `DesktopClockSettingsBridge.setPreferences(...)` / `.attach(...)`（`onPackageLoaded` 另执行 `installSettingsLoader`），
     其余作用域包名不做任何 Hook 安装，直接返回。

2. `app/src/main/resources/META-INF/xposed/scope.list`
   - 由上游 35 个作用域包裁剪为 3 个：`com.android.systemui`、`com.miui.home`、`com.miui.personalassistant`。

3. `app/src/main/java/com/aritxonly/myhypermodifier/runtime/DesktopClockSettingsBridge.java`
   - 广播 extra `mhm_android_widget_stack` 的读取默认值由 `false` 改为 `true`，使堆叠功能开箱即用（仍受 `moduleEnabled` 控制）。

4. `app/src/main/java/com/aritxonly/myhypermodifier/runtime/ModuleDefaultValues.java`
   - 全部布尔默认常量由 `true` 改为 `false`（`MEDIA_ENABLED`、`ISLAND_ENABLED`、`ISLAND_PROGRESS_BAR`、`HIDE_AOD_ACTIONS`、
     `AOD_CLOCK_WEIGHT_ENABLED`、`ABOUT_PHONE_CARDS_ENABLED`、`MI_LINK_MAIN_CARDS_ENABLED`、各
     `*_FLOATING_NAVIGATION_ENABLED`、`AMAP_HIDE_LONG_PRESS_VOICE_TAB_ENABLED`、`SPOTIFY_FAVORITE_BUTTON_ENABLED`、
     `SPOTIFY_SHUFFLE_BUTTON_ENABLED`）。数值与字符串常量（`VOLUME_PANEL_RADIUS`、`MI_LINK_MAIN_CARD_RADIUS`、
     `AOD_CLOCK_WEIGHT`、`HYPER_GLASSIFY_HIDDEN_NAVIGATION_LIFT`、`SETTINGS_*_ENTRY_POSITION`、`MEDIA_LAYOUT_PRESET`）保持不变。

5. `app/src/main/java/com/aritxonly/myhypermodifier/settings/ModifierSettings.kt`
   - `androidWidgetStackEnabled` 默认值 `false` → `true`（数据类默认值、`ModifierSettingsPresets` 的默认集合、
     `ModifierSettingsStore.load` 中 `getBoolean(KEY_DEADLINER_WIDGET_STACK, ...)` 三处一致修改）。
   - `notificationsEnabled`、`shadeBackgroundScaleDisabled`、`controlCenterFollowMiLinkBackgroundMaterial`、
     `controlCenterEnabled` 默认值 `true` → `false`。

6. `app/src/main/java/com/aritxonly/myhypermodifier/ui/MyHyperModifierSettingsApp.kt`
   - 新增常量 `private const val STACK_ONLY_UI = true`。
   - `MyHyperModifierSettingsApp()` 与 `MyHyperModifierDetailSettingsApp(...)` 在读取设置后、建立原有页面骨架前直接渲染
     精简页 `StackOnlySettingsPage`，因此上游的首页与各详情页不再展示。

7. `app/src/main/java/com/aritxonly/myhypermodifier/ui/StackOnlyScreen.kt`（**新增文件**）
   - 只包含一个开关「允许安卓小组件堆叠」及其说明文字的精简设置页，写入 `ModifierSettings.androidWidgetStackEnabled`。
   - 2026-12-03 增加「致谢」区块：列出上游作者 AritxOnly 与贡献者 TerryMifan0406、zzzsw7（点击打开各自的 GitHub 主页）。

8. `README.md`
   - 2026-11-18 起：顶部插入一行指向 `README-STACKONLY.md` / `MODIFICATIONS.md` 的说明，其余内容保持上游原样。
   - 2026-12-03：改写为面向本精简版的独立 README，删除上游的大量发布日志链接、测试清单链接等与本构建无关的内容；上游原始 README 可在本仓库首个提交 `2e9dd9e` 中查看。
   - 2026-12-03：改为中英日三语版本（简体中文 / English / 日本語），顶部提供锚点导航。

9. `README-STACKONLY.md`、`MODIFICATIONS.md`（**新增文档**）
   - 本修改版本的构建、安装与许可证/修改说明。

10. `app/src/main/java/com/aritxonly/myhypermodifier/ui/AuthorRow.kt`、`app/src/main/java/com/aritxonly/myhypermodifier/ui/SystemFeatureSettingsPages.kt`
   - 2026-12-03：`AuthorRow(...)` 新增可选参数 `subtitle: String = "作者 · GitHub"`；上游「关于与致谢」页（`AboutSettingsPage`）在 AritxOnly、TerryMiFan 之后新增贡献者 `zzzsw7`（`authors/zzzsw7.jpg` 头像资源不存在时按原有逻辑留空，不报错）。

另：上述第 1、3、4、5、6、7、10 项涉及的源文件顶部均已加注「Modified file for the HyperModifier "stack-only" build …」的修改声明注释（2026-11-18 / 2026-12-03 添加）。

## 未修改的部分

- 原生层 `app/src/main/cpp/**` 未做任何修改：堆叠实现（`widget_hooks.cpp`、`desktop_clock.cpp`）与上游一致。
- `app/src/main/java/com/aritxonly/myhypermodifier/runtime/**` 下除第 1、3、4 项外的其它特性实现文件未修改（在 `STACK_ONLY` 分支下运行时不安装）。
- `app/build.gradle.kts`、`build.gradle.kts`、`settings.gradle.kts`、`gradle/`、`third_party/`、`docs/`、`phone-presets/`、`design/` 等未修改。

## 分发包内容

- `HyperModifier-stackonly-v1.6.0-release.apk` — 由本源码树构建的 release APK（自建密钥签名，仅 arm64-v8a）。
- `HyperModifier-stackonly-v1.6.0-src.zip` — 与上述 APK 对应的完整源码（本源码树）。
- `stackonly-vs-upstream-v1.6.0.patch` — 相对上游 v1.6.0 的完整差异（`git apply` 可用）。
- `SHA256SUMS.txt` — 上述文件的校验和。