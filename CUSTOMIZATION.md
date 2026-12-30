# GoGoGo 1.12.3 本地化改造说明

本仓库基于 [ZCShou/GoGoGo](https://github.com/ZCShou/GoGoGo) 的 **ReleaseV1.12.3** 源码定制，
保留原版地图选点、地点搜索、历史记录、悬浮摇杆、模拟定位等全部功能，改动重点是不内置作者密钥、
不依赖作者私有服务、地图 AK 由使用者自行填写。

## 与原版的差异

- 移除作者硬编码的百度地图 AK 与 safecode，移除仓库内的作者 keystore 和写死的签名密码；
- 新增运行时 AK：首次启动/设置页填写自己的百度地图 Android SDK AK，**同意隐私政策后**才初始化 SDK；
- 去掉启动时的 GitHub 更新检查、弹窗与下载安装逻辑，去掉侧栏的“检测更新/问题反馈/联系作者”；
- 去掉无效的“离线注册”弹窗；
- 历史记录改为纯本地保存，不再调用百度 Web 逆地理接口；
- 精简权限，移除 okhttp、markwon 依赖；
- 修复 WGS84 手动输入经纬度参数顺序错误、ServiceGo 收到空 Intent 崩溃、MainActivity 生命周期空指针等问题；
  退出界面后模拟服务继续在前台运行（只解绑界面，不停止服务）；
- 构建配置：`compileSdk 34` / `buildToolsVersion 35.0.0`；签名与可选默认 AK 从 `local.properties` 读取。

## 使用自己的百度地图 AK

1. 在[百度地图开放平台](https://lbsyun.baidu.com/)创建 Android SDK 应用，绑定：
   - 包名：`com.rotbartxczm.gogogo`
   - 签名 SHA1：应用内“设置 → 申请 AK 所需的包名与签名 SHA1”可复制（调试包与发布包 SHA1 不同）；
2. 启动应用，同意《用户协议》《隐私政策》后按提示填写 AK；
3. 之后可在“设置 → 地图”中修改 AK，修改后需重启应用生效。

## 构建

环境要求：JDK 17、Android SDK Platform 34、Build-Tools 35.0.0。

`local.properties` 示例（该文件不入库）：

```properties
sdk.dir=D\:\\Android\\Sdk

# 可选：默认 AK；也可以留空，首次启动时在应用内填写
BAIDU_API_KEY=

# 可选：发布签名；不配置时 release 产物不签名
RELEASE_STORE_FILE=../keystore/release.jks
RELEASE_STORE_PASSWORD=
RELEASE_KEY_ALIAS=
RELEASE_KEY_PASSWORD=
```

构建命令：

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

## 注意事项

- 百度地图瓦片、搜索、定位仍使用百度在线服务，需要联网并使用你自己的 AK；
- AK 绑定“包名 + 签名 SHA1”，更换包名或签名后需重新申请/追加 SHA1；
- 本项目继续遵循 GPL-3.0，保留 `LICENSE` 与版权声明；分发修改版时请同时提供源代码。
