<p align="center">
<img src="./docs/images/LOGO.png" height="80"/>
</p>

# 影梭-改版

> 基于开源项目 [ZCShou/GoGoGo](https://github.com/ZCShou/GoGoGo) 的 **1.12.3** 源码（tag `ReleaseV1.12.3`）修改而来，遵循 GPL-3.0。
>
> 本仓库：<https://github.com/RotbartxCZM/GOGOGO>

影梭-改版保留了原版的地图选点、地点搜索、历史记录、悬浮摇杆、模拟定位等全部功能，改动主要围绕“不内置作者密钥、不依赖作者服务、可以本地自用”展开。

## 基于哪个项目

- 原项目：[ZCShou/GoGoGo](https://github.com/ZCShou/GoGoGo)
- 基线版本：**v1.12.3**（`versionCode 1123`、`versionName 1.12.3`，源码 tag `ReleaseV1.12.3`）
- 原项目许可证：GPL-3.0-only，版权归原作者 ZCShou 所有

## 与原版的差异

- **改包名**：`applicationId`、`namespace`、Java 包名由 `com.zcshou.gogogo` 改为 `com.rotbartxczm.gogogo`，可与原版同时安装。
- **地图 AK 自填**：移除作者硬编码的百度地图 AK 与 safecode，不内置任何地图密钥。首次启动同意隐私政策后弹窗填写自己的百度地图 Android SDK AK；之后可在“设置 → 地图”修改（重启生效）。设置页会显示申请 AK 所需的当前包名与签名 SHA1，可复制。
- **延迟初始化 SDK**：只有用户同意隐私政策且已填写 AK 后才初始化百度地图/定位 SDK。
- **移除更新与作者入口**：去掉启动时的 GitHub 更新检查、更新弹窗与下载安装；去掉侧栏“检测更新 / 问题反馈 / 联系作者(Gitee)”；去掉无效的“离线注册”弹窗。
- **历史记录纯本地**：保存历史时不再调用百度 Web 逆地理接口，只写入本地 SQLite。
- **精简权限与依赖**：移除与功能无关的权限；移除仅用于更新弹窗的 markwon（保留百度定位 SDK 内部使用的 okhttp）。
- **修复问题**：修正 WGS84 手动输入经纬度的参数顺序；修复 ServiceGo 收到空 Intent 崩溃；为 MainActivity 生命周期增加空指针保护；退出界面后不再停止模拟服务（由前台服务继续运行）；启动模拟不再强制要求联网；摇杆相关地图图标延迟到 SDK 初始化后创建。
- **构建配置**：签名与可选默认 AK 从本地 `local.properties` 读取；仓库不再包含作者 keystore 与密码；`compileSdk 34`、`buildToolsVersion 35.0.0`。

## 保留的功能

- 地图选点、长按选点、POI 搜索
- 手动输入经纬度（BD09 / GPS(WGS84)）
- 模拟定位启动/停止，GPS / Network 测试 Provider
- 悬浮摇杆（步行 / 跑步 / 骑行速度、换位置、地图、历史）
- 历史记录（保存、搜索、删除、重命名、随机偏移）
- 设置项（速度、海拔、随机偏移、历史有效期等）

## 使用自己的百度地图 AK

1. 到[百度地图开放平台](https://lbsyun.baidu.com/)创建 Android SDK 应用，绑定：
   - 包名：`com.rotbartxczm.gogogo`
   - 签名 SHA1：应用内“设置 → 申请 AK 所需的包名与签名 SHA1”可复制；调试包与发布包的 SHA1 不同。
2. 首次启动，同意《用户协议》《隐私政策》后在弹窗中填写 AK，进入地图。
3. 在手机“开发者选项 → 选择模拟位置信息应用”中选择影梭，然后在地图上选点并点击启动。

> 注意：百度地图瓦片、搜索、定位仍通过百度的在线服务完成，需要联网并使用你自己的 AK，并非完全离线。

## 构建与签名

需要 JDK 17、Android SDK Platform 34、Build-Tools 35.0.0。

在仓库根目录的 `local.properties` 中配置（该文件不入库）：

```properties
sdk.dir=D\:\\Android\\Sdk

# 可选：默认 AK（留空也可以在应用内填写）
BAIDU_API_KEY=

# 发布签名（不配置时 release 产物不签名）
RELEASE_STORE_FILE=D:/path/to/release.jks
RELEASE_STORE_PASSWORD=
RELEASE_KEY_ALIAS=
RELEASE_KEY_PASSWORD=
```

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

## 许可证与声明

- 原项目：<https://github.com/ZCShou/GoGoGo>，作者 ZCShou，许可证 GPL-3.0-only。
- 本改版同样以 GPL-3.0 发布，保留 `LICENSE` 与原作者版权声明；分发修改版时请同时提供源代码。
- 本软件仅供学习、测试、位置功能验证等合法用途。请勿用于违反法律法规或平台规则的场景，使用风险自负。
