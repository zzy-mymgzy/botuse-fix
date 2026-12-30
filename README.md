# Bot Use Fix

Carpet 假人执行 `/player <名称> use continuous` 时，如果准星命中另一个 Carpet 假人，Bot Use Fix 会把本次命中按右键空气处理。这样假人可以继续喝药或吃东西，真人仍可按服务器原有规则查看假人背包。

## 下载

只选一个与服务端匹配的 JAR，放进服务器的 `mods` 文件夹后重启。客户端无需安装。

| Minecraft 正式版 | 下载 | Java |
| --- | --- | --- |
| 1.21 至 1.21.11 | [1.21 系列](https://github.com/zzy-mymgzy/botuse-fix/releases/download/v1.0.0/botuse-1.0.0-mc1.21-1.21.11.jar) | 21+ |
| 26.1、26.1.1 | [26.1 至 26.1.1](https://github.com/zzy-mymgzy/botuse-fix/releases/download/v1.0.0/botuse-1.0.0-mc26.1-26.1.1.jar) | 25+ |
| 26.1.2 | [26.1.2 实测版](https://github.com/zzy-mymgzy/botuse-fix/releases/download/v1.0.0/botuse-1.0.0-mc26.1.2.jar) | 25+ |
| 26.2 | [26.2](https://github.com/zzy-mymgzy/botuse-fix/releases/download/v1.0.0/botuse-1.0.0-mc26.2.jar) | 25+ |

需要 Fabric Loader 0.18.3 或更新版本，以及与游戏版本匹配的 [Fabric Carpet](https://modrinth.com/mod/carpet/versions)。26.1 系列使用 Carpet 26.1+v260402，26.2 使用 26.2+v260616。

## 使用范围

- 自动生效，无需配置。保留原来提供假人背包功能的扩展及其规则。
- 所有 Carpet 假人之间的右键实体交互都会被跳过，包括末影箱等扩展交互。不会穿透假人去操作后面的方块。
- 不改变左键攻击、拾取物品或药水补充逻辑。

## 验证情况

26.1.2 已在实际服务器上确认可用。其他版本已核对 Carpet 注入点并完成分组编译，尚未逐版实机测试。建议先用两名假人测试，确认饮用后有药水效果，真人仍能打开背包。


## 从源码构建

使用 JDK 25 和 PowerShell 7，在仓库根目录执行。将示例路径替换为本地依赖路径。

```powershell
./build.ps1 -Target 26.2 -Classpath 'server.jar;carpet.jar;sponge-mixin.jar;mixinextras-fabric.jar'
```

可选目标为 `legacy`、`26.1`、`26.1.2`、`26.2`。产物位于 `build/`。Linux 和 macOS 的类路径分隔符使用冒号。

- legacy 使用 Fabric Loom 生成的 1.21.6 intermediary 命名空间 Minecraft common JAR 和 Carpet 1.4.176，输出 Java 21 字节码。
- 26.x 使用相应版本服务端包内 META-INF/versions 下的游戏 JAR 和对应的 Carpet，输出 Java 25 字节码。
- 编译使用 Sponge Mixin 0.17.5+mixin.0.8.7 和 MixinExtras Fabric 0.5.5。运行时由 Fabric Loader 提供。
