# Anchor Optimizer

Fabric client mod for **Minecraft 1.21.8 (Java)**.

Removes the vanilla 4-tick right-click cooldown **only** when your crosshair is on a
**charged respawn anchor** and you are **not holding glowstone**. That is it.

- Never detonates automatically: it does not press use, swap items or send interaction packets.
- You still hold / press right-click yourself.
- Optional keybind (unbound by default) to toggle it: Controls → Anchor Optimizer.
- Network latency (ping) is not affected; only the client-side use cooldown is.

> Many servers ban input-timing mods. Check the rules before using it online.

## Build

```bash
gradle wrapper --gradle-version 8.14.3   # once, to generate ./gradlew
./gradlew build
```

Jar: `build/libs/anchor-optimizer-1.0.0.jar`. Needs Java 21, Fabric Loader ≥ 0.16.14 and Fabric API.
GitHub Actions builds it on every push (see the *Actions* tab → artifact).

## Türkçe

Sadece, imleç **dolu bir respawn anchor**'a bakarken ve elinde **glowstone yokken** sağ tık
bekleme süresini (4 tick) kaldırır. Kendiliğinden patlatma yapmaz; sağ tıkı sen basarsın.
Ping'i düşürmez, sadece istemci tarafındaki bekleme süresini kaldırır.

## License

MIT
