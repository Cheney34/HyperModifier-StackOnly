# HyperModifier Stack-Only

**简体中文** · [English](#english) · [日本語](#日本語)

只保留「允许安卓小组件堆叠」的精简构建 / A stack-only build / ウィジェットスタックだけのビルド

---

## 简体中文

[HyperModifier](https://github.com/AritxOnly/HyperModifier) v1.6.0 的精简构建：**只保留「允许安卓小组件堆叠」**，其余功能与设置页全部移除。

- 设置界面只有一个开关，默认开启，装好重启系统界面与桌面即生效
- 作用域仅 3 个：`com.android.systemui`、`com.miui.home`、`com.miui.personalassistant`
- R8 裁剪后 APK 约 4.8 MB

### 下载

[Releases](https://github.com/Cheney34/HyperModifier-StackOnly/releases) 页面提供已签名 APK、完整源码、相对上游的补丁以及 SHA256 校验和。

### 环境要求

- Android 16 / HyperOS（targetSdk 35；堆叠特性需系统 SDK ≥ 36）
- LSPosed / libxposed 环境

### 安装

1. 卸载官方版 HyperModifier（本版为自建签名，与官方不同，会签名冲突）
2. 安装 APK，在 LSPosed 中启用并确认上述 3 个作用域已勾选
3. 重启系统界面与桌面；若要关闭功能，请先把已堆叠的小组件移出

### 构建

见 [README-STACKONLY.md](README-STACKONLY.md)。需要 JDK 21、build-tools 37.0.0、NDK 28.2.13676358、CMake 3.22.1。

### 修改说明

本构建对上游源码的改动见 [MODIFICATIONS.md](MODIFICATIONS.md)（GPLv3 §5(a) 修改声明）。

### 致谢

上游作者与维护者 [AritxOnly](https://github.com/AritxOnly)，代码贡献者 [TerryMifan0406](https://github.com/TerryMifan0406)、[zzzsw7](https://github.com/zzzsw7)。

### 许可

GPL-3.0，与上游一致，全文见 [LICENSE](LICENSE)。上游项目的完整功能说明请见 [上游仓库](https://github.com/AritxOnly/HyperModifier)。

---

## English

A trimmed build of [HyperModifier](https://github.com/AritxOnly/HyperModifier) v1.6.0: **only "allow Android widget stacking" is kept**, every other feature and settings page is removed.

- The settings screen has a single switch, enabled by default; restart System UI and the launcher after installing
- Only 3 scopes: `com.android.systemui`, `com.miui.home`, `com.miui.personalassistant`
- About 4.8 MB after R8 shrinking

### Download

The [Releases](https://github.com/Cheney34/HyperModifier-StackOnly/releases) page provides the signed APK, full source, a patch against upstream, and SHA256 checksums.

### Requirements

- Android 16 / HyperOS (targetSdk 35; the stacking feature needs system SDK ≥ 36)
- LSPosed / libxposed

### Install

1. Uninstall the official HyperModifier (this build uses a self-made signature, so installing over the official one fails)
2. Install the APK, enable it in LSPosed and confirm the 3 scopes above are checked
3. Restart System UI and the launcher; to turn the feature off, first move widgets out of the stack

### Build

See [README-STACKONLY.md](README-STACKONLY.md). Requires JDK 21, build-tools 37.0.0, NDK 28.2.13676358 and CMake 3.22.1.

### Modifications

Changes made to the upstream source are listed in [MODIFICATIONS.md](MODIFICATIONS.md) (GPLv3 §5(a) notice).

### Credits

Upstream author and maintainer [AritxOnly](https://github.com/AritxOnly); code contributors [TerryMifan0406](https://github.com/TerryMifan0406) and [zzzsw7](https://github.com/zzzsw7).

### License

GPL-3.0, same as upstream; see [LICENSE](LICENSE) for the full text. For the complete feature set, see the [upstream repository](https://github.com/AritxOnly/HyperModifier).

---

## 日本語

[HyperModifier](https://github.com/AritxOnly/HyperModifier) v1.6.0 の軽量ビルドです。**「Android ウィジェットのスタックを許可する」だけを残し**、その他の機能と設定画面はすべて削除しています。

- 設定画面にはスイッチが 1 つだけ。初期値は有効で、インストール後にシステム UI とランチャーを再起動すると反映されます
- スコープは 3 つだけ：`com.android.systemui`、`com.miui.home`、`com.miui.personalassistant`
- R8 による縮小後、APK は約 4.8 MB

### ダウンロード

[Releases](https://github.com/Cheney34/HyperModifier-StackOnly/releases) ページで、署名済み APK、完全なソース、上流との差分パッチ、SHA256 チェックサムを配布しています。

### 動作環境

- Android 16 / HyperOS（targetSdk 35、スタック機能にはシステム SDK 36 以上が必要）
- LSPosed / libxposed 環境

### インストール

1. 公式版 HyperModifier をアンインストールします（本ビルドは独自署名のため、公式版の上には上書きインストールできません）
2. APK をインストールし、LSPosed で有効化して上記 3 つのスコープにチェックが入っていることを確認します
3. システム UI とランチャーを再起動します。機能を無効にする場合は、先にスタック内のウィジェットを外してください

### ビルド

[README-STACKONLY.md](README-STACKONLY.md) を参照してください。JDK 21、build-tools 37.0.0、NDK 28.2.13676358、CMake 3.22.1 が必要です。

### 変更内容

上流ソースへの変更点は [MODIFICATIONS.md](MODIFICATIONS.md) に記載しています（GPLv3 §5(a) の変更告知）。

### 謝辞

上流の作者・メンテナ [AritxOnly](https://github.com/AritxOnly)、コード貢献者の [TerryMifan0406](https://github.com/TerryMifan0406) と [zzzsw7](https://github.com/zzzsw7)。

### ライセンス

上流と同じ GPL-3.0 です。全文は [LICENSE](LICENSE) を参照してください。上流の全機能については [上流リポジトリ](https://github.com/AritxOnly/HyperModifier) をご覧ください。
