# 生存锁血 / Survival God Mode

目标环境：Minecraft 26.1.1、Fabric Loader 0.19.3、Fabric API 0.145.3+26.1.1、Java 25。

## 功能
- 游戏内按 Enter 切换伤害免疫，再按一次关闭。
- 服务端取消玩家受到的伤害，适用于单人游戏（集成服务端）和安装了本模组的 Fabric 服务器。
- 创造模式和旁观模式不受此开关影响；生存/冒险模式可用。
- 断开服务器时自动清除开关状态。

## 构建
需要 JDK 25 和 Gradle 9.4 或更新版本。进入项目目录执行：

```bash
gradle build
```

构建产物位于 `build/libs/survival-god-mode-1.0.0.jar`。

## 安装
将 JAR 放入 `.minecraft/mods`。客户端必须安装 Fabric API；多人服务器也必须安装本模组和 Fabric API。服务器端安装后，客户端按 Enter 才能切换。

注意：这是伤害事件层面的完全免疫，不会阻止 `/kill`、命令直接修改生命值或某些非伤害型强制死亡机制。
