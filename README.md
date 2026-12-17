<p align="center">
  <img src="screenshots/KillMyAppsBanner.png" alt="KillMyApps - Android app killer" width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/github/v/release/dedeadend/KillMyApps?style=for-the-badge&color=green&logo=android" alt="Latest release" />
  <img src="https://img.shields.io/github/downloads/dedeadend/KillMyApps/total?style=for-the-badge&color=orange&logo=github" alt="Total downloads" />
  <img src="https://api.visitorbadge.io/api/visitors?path=dedeadend%2Fkillmyapps&label=Views&countColor=blue" alt="Repository views" />
  <img src="https://img.shields.io/github/license/dedeadend/KillMyApps?style=for-the-badge&color=yellow" alt="GPL-3.0 license" />
</p>


# ❄️ KillMyApps

> **简体中文汉化版（非官方）**
> 本仓库是 [dedeadend/KillMyApps](https://github.com/dedeadend/KillMyApps) v1.7（commit `ac97edd`）的简体中文汉化版，界面文案全部译为简体中文并重新签名打包，功能与上游一致。本仓库由 [alimjan3x](https://github.com/alimjan3x) 维护：简体中文汉化、维吾尔语本地化与 UKIJ Zilwa 字体支持。改动说明见 [简体中文汉化说明](#-简体中文汉化说明)。

KillMyApps is an Android utility for terminating running applications through **Root** or **Shizuku**. It helps extend battery life, improve gaming performance, and free up system resources. **It also helps reduce intrusive notifications, unwanted background activity, tracking and telemetry**.

> [!IMPORTANT]
> All of the kill features requires **Root** or **Shizuku** access. Without any of these, Android's standard **Force Stop** action must be used manually for individual applications.


## ✨ Features

- ⚡ **One-Tap Kill**: Terminate running applications with a single tap.
- 🔰 **Killer Engine**: Choose between **Root**, **Shizuku** and **Shizuku+** as the execution layer.
- 🔥 **Kill Levels**: Choose between **Soft**, **Deep** and **Killer** levels to control how aggressively applications are terminated.
- 🛡️ **Source Mode**: Filter the running-app list by **User**, **Launchable** or **System** applications.
- 🔎 **Selection Mode**: Control which applications are included in the kill operation using **Include** or **Exclude** mode.
- 🛑 **Hide Critical Apps**: Keep critical applications out of the list by hiding essential system applications, default user apps, and KillMyApps itself.
- ⏰ **Auto Killer**: Automatically terminate running applications when the screen turns off or at a scheduled daily time.
- 💾 **Backup & Restore**: Back up your settings and app selections to local storage and restore them whenever needed.
- 🫧 **Quick Settings Tile**: Run actions directly from Android Quick Settings.
- 🧩 **Home Screen Widgets**: Choose from 9 widget variants to quickly access actions.
- 💧 **Launcher Shortcuts**: Access Kill, Sleep and Kill+Sleep directly from your launcher.
- 🔋 **Save Battery**: Stop unnecessary background activity that can continue consuming battery.
- 🚀 **Improve Performance**: Free up system resources for high-demand tasks like gaming.
- 🔒 **Enhance Privacy**: Reduce unwanted background activity from applications that do not need to remain running.
- 🍃 **Material UI**: A simple and modern interface for managing the kill operation.


## ⚙️ How It Works

KillMyApps displays currently running applications on its main screen. All kill operations are performed only on applications that are present in that list.

The list can be filtered using the available source and selection options:

- **Source Mode** filters the running applications by categories such as **User**, **Launchable** or **System**.
- **Exclude Mode** keeps the selected applications out of the kill operation.
- **Include Mode** limits the kill operation to the applications selected by the user.
- **Hide Critical Apps** removes selected critical applications from the visible list, including essential system applications, default user apps, and KillMyApps itself.

When the kill action is triggered, KillMyApps uses the selected **Killer Engine** to perform the required system-level operation on the running applications that remain within the selected scope.

The selected **Kill Level** controls how aggressively applications are terminated.


## 📸 Screenshots

| Dark Theme | Quick Tile | Light Theme |
|:---:|:---:|:---:|
| <img src="screenshots/screenshot2.png" alt="KillMyApps dark theme on Android"> | <img src="screenshots/screenshot3.png" alt="KillMyApps Quick Settings tile"> | <img src="screenshots/screenshot1.png" alt="KillMyApps light theme on Android"> |


## 📥 Getting Started

### Requirements

- Android 9.0+ (Pie)
- **Root** or **Shizuku** for the kill operation

### Installation

1. Download the latest APK from the [Releases Page](https://github.com/dedeadend/KillMyApps/releases/latest).
2. Install the APK on your Android device.
3. Grant **Root** or **Shizuku** access when requested.
4. Enjoy 💚

> [!NOTE]
> Since KillMyApps is a self-signed APK not distributed via the Google Play Store, Google Play Protect may flag it as "Unknown". As an open-source project, you can always audit the source code yourself or build the APK from source to ensure total transparency.


## ❤️ Donation

If you find this project helpful, please give it a ⭐

You can also support the development through a donation:

<div align="left">
  <a href="https://nowpayments.io/donation/dedeadend" target="_blank" rel="noreferrer noopener">
    <img src="https://nowpayments.io/images/embeds/donation-button-black.svg" height="40" alt="Crypto donation button by NOWPayments">
  </a>
</div>


## 🌐 Stay Connected

KillMyApps is one of the **DeDeadend** projects:

<div align="left">
  <a href="https://dedeadend.github.io/projects/killmyapps/" target="_blank" rel="noreferrer noopener">
    <img src="https://img.shields.io/static/v1?message=Website&logo=firefox&label=&color=000000&logoColor=white&labelColor=&style=for-the-badge" height="30" alt="DeDeadend Website" />
  </a>
  <a href="https://t.me/dedeadend_projects" target="_blank" rel="noreferrer noopener">
    <img src="https://img.shields.io/static/v1?message=Channel&logo=telegram&label=&color=000000&logoColor=white&labelColor=&style=for-the-badge" height="30" alt="DeDeadend Telegram Channel" />
  </a>
  <a href="https://t.me/dedeadend_community" target="_blank" rel="noreferrer noopener">
    <img src="https://img.shields.io/static/v1?message=Community&logo=telegram&label=&color=000000&logoColor=white&labelColor=&style=for-the-badge" height="30" alt="DeDeadend Telegram Community" />
  </a>
  <a href="https://t.me/dedeadend" target="_blank" rel="noreferrer noopener">
    <img src="https://img.shields.io/static/v1?message=Profile&logo=telegram&label=&color=000000&logoColor=white&labelColor=&style=for-the-badge" height="30" alt="DeDeadend Telegram Profile" />
  </a>
</div>


## 🇨🇳 简体中文汉化说明

- **下载安装**：见 [Releases](https://github.com/alimjan3x/KillMyApps-zh-CN/releases/latest)，文件 `KillMyApps-v1.7.3-zh-CN.apk`（约 2.5 MB，已签名）。
- **汉化基线**：上游 `dedeadend/KillMyApps` v1.7（commit `ac97edd`），仅修改界面文案，不改动清理逻辑。
- **多语言**：全部界面文案已抽取为字符串资源，支持简体中文（默认）与维吾尔语（`values-ug`）；可在「设置 → 应用语言」中切换跟随系统 / 简体中文 / ئۇيغۇرچە。
- **维吾尔字体**：维吾尔语界面使用 `UKIJZilwa.ttf`（来自 UyCode/uyfonts），通过 `values-ug` 主题默认字体与视图遍历应用到界面、列表项、弹窗与提示。
- **覆盖范围**：主界面与搜索提示、设置页全部选项与说明、首次启动授权弹窗、备份/恢复预览对话框、Toast 与错误提示、通知栏与通知渠道、快捷设置磁贴、桌面小组件、启动器快捷方式、应用清单中的组件标签。
- **保留原文**：应用名 `KillMyApps`、`Root`、`Shizuku`、`Shizuku+` 以及原作者 `DeDeadend` 署名。
- **致谢与捐赠**：中文汉化、维吾尔语本地化：alimjan3x；捐赠入口改为应用内微信收款二维码（点击二维码可保存到相册）。
- **构建方式**：JDK 21 + Android SDK（compileSdk 37），执行 `./gradlew :app:assembleRelease`，使用自签名证书签名。
- **安装提示**：自签名 APK 与官方版签名不同，**无法覆盖安装**，请先卸载官方版（可先在应用内备份应用名单，安装后再恢复）。清理功能仍需 **Root** 或 **Shizuku**。
- **开源协议**：本项目沿用 GPL-3.0，原始代码版权归 [DeDeadend](https://github.com/dedeadend) 所有，汉化部分同样以 GPL-3.0 发布。


## ⚖️ License

Distributed under the GPL-3.0 License. See [LICENSE](LICENSE) for more information.


---


<div align="center">
  Developed with 💚 by <a href="https://github.com/dedeadend">DeDeadend</a>
</div>
