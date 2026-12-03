# HyperModifier Stack-Only（堆叠精简版）

[HyperModifier](https://github.com/AritxOnly/HyperModifier) v1.6.0 的精简构建：**只保留「允许安卓小组件堆叠」**，其余功能与设置页全部移除。

- 设置界面只有一个开关，默认开启，装好重启系统界面与桌面即生效
- 作用域仅 3 个：`com.android.systemui`、`com.miui.home`、`com.miui.personalassistant`
- R8 裁剪后 APK 约 4.8 MB

## 下载

[Releases](https://github.com/Cheney34/HyperModifier-StackOnly/releases) 页面提供已签名 APK、完整源码、相对上游的补丁以及 SHA256 校验和。

## 环境要求

- Android 16 / HyperOS（targetSdk 35；堆叠特性需系统 SDK ≥ 36）
- LSPosed / libxposed 环境

## 安装

1. 卸载官方版 HyperModifier（本版为自建签名，与官方不同，会签名冲突）
2. 安装 APK，在 LSPosed 中启用并确认上述 3 个作用域已勾选
3. 重启系统界面与桌面；若要关闭功能，请先把已堆叠的小组件移出

## 构建

见 [README-STACKONLY.md](README-STACKONLY.md)。需要 JDK 21、build-tools 37.0.0、NDK 28.2.13676358、CMake 3.22.1。

## 修改说明

本构建对上游源码的改动见 [MODIFICATIONS.md](MODIFICATIONS.md)（GPLv3 §5(a) 修改声明）。

## 致谢

上游作者与维护者 [AritxOnly](https://github.com/AritxOnly)，代码贡献者 [TerryMifan0406](https://github.com/TerryMifan0406)、[zzzsw7](https://github.com/zzzsw7)。

## 许可

GPL-3.0，与上游一致，全文见 [LICENSE](LICENSE)。上游项目的完整功能说明请见 [上游仓库](https://github.com/AritxOnly/HyperModifier)。
