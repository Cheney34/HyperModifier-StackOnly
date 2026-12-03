# HyperModifier StackOnly（堆叠精简版）

本仓库是 [HyperModifier](https://github.com/AritxOnly/HyperModifier) **v1.6.0** 的修改版本，只保留其中一个功能：

> **允许安卓小组件堆叠** — 让安卓小组件也能加入 HyperOS 系统桌面的「堆叠」分组。

上游的其它特性（通知与控制中心、玻璃材质、超级岛与媒体、锁屏、状态栏、手势提示线、系统设置的各类开关、各 App 的悬浮导航栏与页面等）在本构建中：

- 默认全部关闭（`ModuleDefaultValues` / `ModifierSettings` 的默认值已改为 `false`）；
- 设置界面不再提供它们的入口（只保留一个开关页）；
- 相关 Hook 在运行时不安装（入口 `MyHyperModifier` 在 `STACK_ONLY` 分支直接返回，只有 `com.android.systemui` 进程仍会建立设置下发桥）。

## 原理简述

堆叠是 **原生层实现**，只在系统桌面 `com.miui.home` 进程生效：

1. `libmhm_desktop_clock.so` 在 `com.miui.home` 的 `native_init` 中安装 Hook（`app/src/main/cpp/desktop_clock.cpp`）；
2. `widget_hooks.cpp` 拦截 `Bundle.getBoolean`，当 key 为 `miuiWidget` 且开关打开时返回 `0x100`，从而放开 Android provider 小组件的 MIUI 堆叠资格；
3. 开关状态由系统界面 `com.android.systemui` 进程通过广播 `com.android.systemui.fsgesture`（extra `mhm_android_widget_stack`）下发给桌面进程，实现在 `DesktopClockSettingsBridge.java` 与 `desktop_clock.cpp` 的 receiver hook。

因此作用域只需要（且已固定为）：

```
com.android.systemui
com.miui.home
com.miui.personalassistant
```

## 环境要求

- Android 16 / HyperOS（`SDK_INT >= 36`，堆叠开关在低于该版本的设备上不可用）；
- LSPosed（Xposed API 102，`io.github.libxposed`）；
- 仅 **arm64-v8a**。

## 安装

1. 如果装过官方版 HyperModifier，**先卸载**（本构建使用独立签名，覆盖安装会因签名不一致失败）。
2. 安装 `HyperModifier-stackonly-v1.6.0-release.apk`。
3. 在 LSPosed 中启用模块，作用域勾选：**系统界面**、**系统桌面**、**智能助理**。
4. 重启系统界面与系统桌面（或直接重启手机）。
5. 打开本 App，确认「允许安卓小组件堆叠」为开启（默认已开启）。

关闭该功能前，请先把已经放进堆叠的安卓小组件移出堆叠分组，再关闭开关并重启桌面。

## 构建

与上游相同的 Gradle/CMake 工程，仅多出上文所述的裁剪。需要：

- JDK 21（上游 `gradle/gradle-daemon-jvm.properties` 指定 `toolchainVersion=21`）；
- Android SDK：`compileSdk 37`、`build-tools 37.0.0`；
- NDK `28.2.13676358`、CMake `3.22.1`（原生层编译）；
- 网络可访问 Google Maven / Maven Central（首次构建需要下载依赖）。

步骤：

```bash
# 1) 指向本机 SDK（该文件不应提交/分发）
echo 'sdk.dir=/path/to/android-sdk' > local.properties

# 2) 构建 debug（自动使用 debug 签名，可直接安装测试）
./gradlew assembleDebug

# 3) 构建 release（需自备签名，否则产出未签名 APK）
./gradlew assembleRelease \
  -PhypermodifierStoreFile=/path/to/keystore.jks \
  -PhypermodifierKeyAlias=<alias> \
  -PhypermodifierSigningPassword=<password>
```

签名参数也可以写在 `signing.local.properties`（格式见 `signing.properties.example`），或通过环境变量 `HYPERMODIFIER_SIGNING_PASSWORD` 提供密码。

release 构建会启用 R8（`isMinifyEnabled = true`），未使用的上游特性代码基本会被裁掉，这也是本 APK 体积明显小于官方版的原因。`app/proguard-rules.pro` 里的 `-adaptresourcefilecontents META-INF/xposed/java_init.list` 会在混淆后自动改写 Xposed 入口类名，请勿删除。

## 致谢

上游作者与维护者 [AritxOnly](https://github.com/AritxOnly)，代码贡献者 [TerryMifan0406](https://github.com/TerryMifan0406)、[zzzsw7](https://github.com/zzzsw7)。本精简版只是在他们工作的基础上做裁剪，功能本身的功劳属于上游。

## 许可证

本修改版本以 **GNU General Public License v3.0** 分发，全文见 [LICENSE](LICENSE)。它是基于上游 HyperModifier v1.6.0（同样以 GPL-3.0 分发）的修改版本，修改内容与日期见 [MODIFICATIONS.md](MODIFICATIONS.md)。

第三方组件与素材的许可证归属见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)（Material Symbols 图标为 Apache-2.0，涉及 MIT/Apache-2.0 的引用组件也一并保留在其原始许可证下）。

上游的功能说明、文档与变更日志请见 [上游仓库](https://github.com/AritxOnly/HyperModifier)；本仓库的 `README.md` 已改写为只描述本构建，不再保留上游的运行日志链接。