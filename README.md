# WriteTi

> 极简体重记录：石灰白纸面、墨黑文字与液态玻璃控件。

![WriteTi banner](docs/banner.png)

[![License](https://img.shields.io/badge/license-CC%20BY--NC--SA%204.0-111111)](LICENSE)
[![Latest release](https://img.shields.io/github/v/release/tourisain/WriteTi?color=111111)](https://github.com/tourisain/WriteTi/releases/latest)
![Platform](https://img.shields.io/badge/Android-8.0%2B-3DDC84)
![Language](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)

[下载 APK](https://github.com/tourisain/WriteTi/releases/latest) · [更新日志](CHANGELOG.md) · [问题反馈](https://github.com/tourisain/WriteTi/issues) · [参与贡献](CONTRIBUTING.md)

## 简介

WriteTi 是 Android 端的极简体重记录应用，设计取向为 iOS 18 风格的留白与层级：石灰白 `#F2EFE8`、墨黑 `#111111`、Bodoni Moda / Cormorant Garamond / Inter 字体，以及来自 [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) 的液态玻璃按钮。

- 应用名：**WriteTi**
- 包名：`com.tourisain.writeti`
- 当前版本：**1.0.2**（versionCode 3）
- 最低系统：Android 8.0（API 26） · 目标系统：Android 17（API 37）
- 技术栈：Kotlin + Jetpack Compose

## 特性

- 首页：今日 / 最近体重、较上次变化、极简趋势曲线，以及可点击编辑的历史记录。
- 录入面板：0.1 kg 吸附标尺、前后日期切换、液态玻璃的加减 / 关闭 / 保存按钮。
- 设置页保留数据说明、清空记录（带二次确认）与版本、开发者信息。
- 全部数据仅保存在本机 `SharedPreferences`，无网络权限，`allowBackup=false`。
- 自适应启动图标：石灰白底 + Bodoni 艺术字母 `Wt`，含 Android 13 单色图标。
- 液态玻璃按钮无描边、无底部高光线条，仅保留折射与柔和投影。

## 下载安装

最新版 APK 通过 [GitHub Releases](https://github.com/tourisain/WriteTi/releases/latest) 发布：

- `WriteTi-1.0.2.apk`（[下载](https://github.com/tourisain/WriteTi/releases/download/v1.0.2/WriteTi-1.0.2.apk)）
- SHA-256：

```text
31491256938f1fff693b8dff257c6127cd76d8aacd016850617910f40d6485e5  WriteTi-1.0.2.apk
```

```bash
adb install -r WriteTi-1.0.2.apk
```

应用锁定竖屏。最低 API 26，发行包使用 APK Signature Scheme v2 + v3。

## 构建

环境要求：JDK 21、Android SDK Platform 37.2、Build-Tools 37.0.0、Gradle 9.9.3（项目自带 wrapper）。

1. 在项目根目录创建 `local.properties`（不提交）：

   ```properties
   sdk.dir=/path/to/Android/Sdk
   ```

2. 构建调试包：

   ```bash
   ./gradlew :app:assembleDebug
   ```

3. 发行构建需要自己的签名密钥，放在 `signing/writeti-release.jks` 与 `signing/keystore.properties`（均已被 `.gitignore` 忽略）：

   ```bash
   bash scripts/release.sh none    # 保持当前版本构建
   bash scripts/release.sh         # 递增 patch 与 versionCode
   bash scripts/release.sh minor   # 递增 minor
   bash scripts/release.sh major   # 递增 major
   ```

发行脚本会校验 APK 签名、证书指纹、包名与版本号，并在 `dist/` 输出 APK、SHA-256 与校验报告。**仓库不含发布签名密钥**；如果只有临时签名需求，可使用自己的调试签名或自行生成密钥库。

## 项目结构

```text
app/src/main/
  java/com/tourisain/writeti/
    MainActivity.kt          edge-to-edge 入口
    WriteTiApp.kt            页面、录入面板、确认弹窗状态
    data/                    JSON 本地存储
    ui/                      首页、设置、标尺、趋势、玻璃按钮
    util/                    日期与数字格式
  res/font/                  Bodoni Moda / Cormorant Garamond / Inter / Noto SC 子集
  res/mipmap-*/              自适应图标资源
assets/fonts/                设计用完整字体（未打包进 APK）
scripts/
  bump_version.py            versionCode + 语义化版本
  release.sh                 构建 + 签名 + 校验 + 归档
docs/                        横幅与图标
version.properties           当前发行版本
```

## 技术栈

- Kotlin + Jetpack Compose（foundation / animation，无 Material 组件）
- `io.github.kyant0:backdrop:2.0.2`、`io.github.kyant0:shapes:1.2.1`（AndroidLiquidGlass）
- `SharedPreferences` 本地存储；无网络依赖

## 权限与隐私

- **不申请任何权限**，没有网络权限。
- 体重数据只保存在本机；卸载应用或「清空所有记录」会删除数据。
- `allowBackup=false`，数据不会随系统备份离开设备。

## 第三方与致谢

- [AndroidLiquidGlass / Backdrop](https://github.com/Kyant0/AndroidLiquidGlass)，Apache License 2.0。
- Bodoni Moda、Cormorant Garamond、Inter、Noto Sans SC / Noto Serif SC，SIL Open Font License 1.1。
- AndroidX / Jetpack Compose，Apache License 2.0。

完整声明见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

## 许可证

本项目**源代码**采用 [Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International（CC BY-NC-SA 4.0）](LICENSE)：

- **署名**：再分发或修改时须保留作者署名（tourisain）与许可链接，并说明是否做过修改；
- **非商业**：不得将本项目用于商业目的；商业使用必须事先取得作者的书面许可；
- **相同方式共享**：基于本项目创作的派生作品须以相同的 CC BY-NC-SA 4.0 许可发布。

该许可证不是 OSI 认可的软件开源许可证。

商业授权请联系作者：tourisain <tourisain@163.com>。

Copyright © 2026 tourisain

本仓库不包含发布签名密钥（`*.jks`、`keystore.properties`、`local.properties`）与构建产物；APK 仅通过 Releases 提供。第三方组件、字体与素材仍遵循各自原有的许可证。
## 参与贡献

欢迎通过 [Issues](https://github.com/tourisain/WriteTi/issues) 反馈问题或提出建议，也欢迎提交 Pull Request。请先阅读 [CONTRIBUTING.md](CONTRIBUTING.md) 与 [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)；安全问题请按 [SECURITY.md](SECURITY.md) 私下报告。

## 联系

- 作者：tourisain
- 邮箱：tourisain@163.com
