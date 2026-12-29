# SeedGen Vulkanite (SGVK) 0.1.0 — Decompiled Source (Server Downloads Removed)

Decompiled source code of **SeedGen Vulkanite (SGVK) 0.1.0** by Möbius for **Minecraft 1.20.1 (Forge)** and **Minecraft 26.3 (Fabric)**, with the server-side mod download feature removed for safety.

This is a modified, source-only decompilation—not the author's official release. There are no `.jar` files or build scripts in this repository; it is strictly for reading and inspecting the code.

## Why it is gutted

In the original December 2026 pre-release, a server could put mod jars on a player's PC with one click:

1. The server said you were missing mods, and chat showed an `[Install]` button.
2. Clicking it got the jars from Modrinth or CurseForge, or from the server itself when they were not found there.
3. They were copied into your `mods` folder and ran the next time the game started.

A malicious server could have used that to run anything it liked on your PC:

- The server picked the names you saw and the hashes its own files were checked against, so any jar could be offered under any name.
- The file name was not checked, so a jar could land outside the `mods` folder or replace one you already had.
- Sharing was on by default for servers.

## What was removed

The same five files in both versions, under `mobius/sgvulkanite/`:

| File | What is gone |
|---|---|
| `net/SharedWorldgen.java` | the `[Install]` and `[Download]` buttons, the Modrinth and CurseForge downloads, the copy of a server's file into `mods` |
| `net/WorldgenShare.java` | the server sending mod files and data packs |
| `net/MultiplayerClient.java` | the player's side of receiving those files |
| `SGVulkanite.java` | the commands `worldgen accept` and `worldgen install` |
| `SGVulkaniteConfig.java` | the CurseForge key setting |

Everything else is the same as the original. Chat still tells you which mods a server wants, and you add them yourself.

## What a server can still do

- Share its seed and distant terrain with you. That is what the mod is for.
- Offer its settings for mods you already have. If you click `[Use the server's settings]`, they are written to your `config` folder and your old ones are kept in `config/sgvulkanite-backup`.
- Show a `[Get it here]` link in chat, with an address the server owner typed in. It opens your browser, so treat it like any link from a stranger.

`[Copy to mods folder]` is still there too. It only copies jars you put into SGVK's own folder yourself.

## How far this was checked

- Both versions were compared with the original: only those five files differ, and none of the download code is left.
- Servers for both versions start and stop cleanly with the cut code. The game itself, with a window, was not tested.
- No malware was found in the original. That comes from reading the code, much of which has scrambled names, so it is no guarantee.

## What is in here

| Folder | What it is |
|---|---|
| `1.20.1-forge/` | the Minecraft 1.20.1 Forge version |
| `26.3-fabric/` | the Minecraft 26.3 Fabric version |
| `26.3-fabric/seedgen-core/` | the world generator, a separate jar inside the 26.3 one |

Inside each version:

- `mobius/`: the Java code. `sgvulkanite` is the renderer, networking and commands, `seedgen` is the world generator (in 26.3 it sits in `seedgen-core/`).
- `assets/`: shaders and icons.
- `sgvulkanite/rules/`: compressed data files, one per mod and dimension.
- `META-INF/` and the `.json` files in the root: mod info and mixin settings.

Good to know:

- Decompiled with Vineflower. Many class and method names were already scrambled in the jar.
- One method per version would not decompile: `mCPNYJzdmc` in `pf47f8a2d/CLDxiaSqok.java` (Forge) and `moXBFfwRAA` in `pf0b2386f/CgPaJOKCtq.java` (26.3). Their bytecode is there as comments.
- The libraries packed in the jars (LWJGL OpenCL, MixinExtras) are left out.
- There is no build setup.