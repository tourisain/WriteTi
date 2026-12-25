# WriteTi

Android 端的 iOS 18 风格极简体重记录软件。

- 软件名：**WriteTi**
- 包名：`com.tourisain.writeti`
- 当前版本：`1.0.2`（versionCode `3`）
- 最低系统：Android 8.0（API 26）
- 目标系统：Android 17（API 37）
- 技术栈：Kotlin + Jetpack Compose
- 液态玻璃：`io.github.kyant0:backdrop:2.0.2`（[AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass)）
- 设计：石灰白 `#F2EFE8` + 墨黑 `#111111`；Bodoni Moda / Cormorant Garamond / Inter / Noto Sans SC / Noto Serif SC
- 按钮：纯液态玻璃，**无描边、无高光线条**，仅保留玻璃折射与柔和投影

## 已实现

- 顶栏只有最左侧的 `WriteTi` 字标与最右侧的液态玻璃设置按钮；无图标、无中文标题，二者在同一水平中线上对齐。
- 首页：今日/最近体重、较上次变化、极简趋势曲线、可点击编辑的历史记录。
- 录入面板：0.1 kg 吸附标尺、前后日期切换、液态玻璃加减/关闭/保存按钮。
- 设置页：只保留数据说明、清空记录（带二次确认）与版本信息。
- 全部数据仅保存在本机 SharedPreferences，无网络权限，`allowBackup=false`。
- 自适应启动图标：石灰白底 + Bodoni 艺术字母 `Wt`，含 Android 13 单色图标。
- 发行版：v2 + v3 签名，签名证书指纹自动校验。
- 1.0.1 修复：移除按钮自定义描边和底部高光线条，避免底部出现不匹配的细线。

## 安装包

本机已生成并校验：

```
/sdcard/Download/002/WriteTi-1.0.2-3.apk
/sdcard/Download/DSH-Go/WriteTi-1.0.2-3.apk
```

SHA-256：

```
31491256938f1fff693b8dff257c6127cd76d8aacd016850617910f40d6485e5
```

签名证书 SHA-256：

```
8C:19:6C:AC:CA:89:E1:22:A7:14:3B:AE:25:23:D7:DD:12:D1:CB:E0:68:D2:0F:14:F3:2D:B8:4D:78:B4:2E:23
```

> 本项目最低 API 26，发行包使用 APK Signature Scheme v2 + v3；v1（JAR）为 false 是正常现象，不影响 Android 8.0 及以上安装。

## 构建

环境：JDK 21、Android SDK Platform 37.2、Build-Tools 37.0.0、Gradle 9.9.3（项目自带 wrapper）。

`local.properties` 已指向本机 SDK：

```
sdk.dir=/root/android-sdk
```

构建调试包：

```bash
./gradlew :app:assembleDebug
```

## 发行与自动版本

```bash
./scripts/release.sh          # 默认 patch：1.0.2 -> 1.0.3，versionCode +1
./scripts/release.sh minor    # 1.0.2 -> 1.1.0
./scripts/release.sh major    # 1.0.2 -> 2.0.0
./scripts/release.sh none     # 保持当前版本重新构建
```

每次发行会自动：

1. 递增 `version.properties` 中的 `VERSION_CODE`（Android 要求单调递增）与语义化 `VERSION_NAME`。
2. 使用 `signing/writeti-release.jks` 签名。
3. 用 `apksigner` 校验 v2/v3 签名，并与 `signing/cert.sha256` 比对证书指纹。
4. 校验 `applicationId = com.tourisain.writeti` 与版本号。
5. 输出到 `dist/WriteTi-<版本>-<code>.apk`，并复制到 `/sdcard/Download/002` 与 `/sdcard/Download/DSH-Go`。
6. 构建或校验失败时自动恢复 `version.properties`。

## 签名密钥（务必备份）

```
signing/writeti-release.jks      # 4096 位 RSA，有效期 30 年
signing/keystore.properties      # 密钥密码
signing/cert.sha256              # 期望证书指纹
```

后续所有更新必须使用同一把密钥，否则无法覆盖安装。请把整个 `signing/` 目录备份到安全位置；不要把该目录提交到公开仓库。

## 目录

```
app/src/main/java/com/tourisain/writeti/
  MainActivity.kt          # edge-to-edge、浅色系统栏
  WriteTiApp.kt            # 页面、录入面板、确认弹窗状态
  data/                    # JSON 本地存储
  ui/                      # 首页、设置、标尺、趋势、玻璃按钮
  util/                    # 日期与数字格式
scripts/
  bump_version.py          # versionCode + 语义化版本
  release.sh               # 构建 + 签名 + 校验 + 归档
assets/                    # 图标生成脚本、字体、设计预览
```

## 更新记录

- **1.0.2 (versionCode 3)**：设置 → 关于 中新增开发者邮箱 `tourisain@163.com`。
- **1.0.1 (versionCode 2)**：移除所有液态玻璃按钮的描边与底部高光线条，改为无描边纯玻璃 + 柔和投影。
- **1.0.0 (versionCode 1)**：首次发布。

## 备注

- 没有安装测试；按你的要求，安装包构建、签名校验完成后即交付，由你自行安装体验。
- 体重数据只在本机；卸载或“清空所有记录”会删除数据。
- 应用锁定竖屏，以保持 iOS 18 式版式。

## 开源许可

本项目**源代码**采用 [PolyForm Noncommercial License 1.0.0](LICENSE)（该许可属于「源码可用」许可，并非 OSI 定义的开源许可）：

- 可以自由学习、研究、修改、二次开发和再分发；
- **仅限非商业用途**；任何商业使用都必须事先取得作者的书面许可；
- 再分发或发布修改版本时，须保留本许可证及原有的版权与署名声明。

如需商业授权，请联系作者：tourisain <tourisain@163.com>。

Copyright © 2026 tourisain

注意：

- 本仓库不包含发布签名密钥（`*.jks`、`keystore.properties`、`local.properties`）与构建产物，自行构建请使用自己的签名配置。
- 第三方组件、字体、素材仍遵循其原有许可证，详见正文中的第三方声明 / 许可与署名或仓库内的许可文件。
- 特别注意：`third_party/p7zip/` 以及由它构建的 `app/src/main/jniLibs/libp7zip.so` 等属于第三方代码，遵循 GNU LGPL 2.1 / GPL 2.0 及 unRAR 许可限制，**不受本项目的非商业许可覆盖**；再分发时须同时遵守其原有许可并提供对应源码。

