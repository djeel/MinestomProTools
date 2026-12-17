<div align="center">

# MinestomProTools

**WorldEdit tools for Minestom, adapted for Creator mode.**

Pro Tools backend for the Gangui Creator mode (combats): a WorldEdit platform implementation for Minestom server software, so builders get the classic selection and edit commands inside a Minestom server.

![Java](https://img.shields.io/badge/Java-Gradle-000000?style=flat-square&logo=openjdk&logoColor=white)
![Minestom](https://img.shields.io/badge/Minestom-extension-7C3AED?style=flat-square)
![WorldEdit](https://img.shields.io/badge/WorldEdit-core%207.2.12-7C3AED?style=flat-square)
![Fork](https://img.shields.io/badge/fork-Hypejet--Archive%2FMinestomWorldEdit-7C3AED?style=flat-square)

[Why MinestomProTools](#why-minestomprotools) · [What it does](#what-it-does) · [Install](#install) · [How it works](#how-it-works) · [Configuration](#configuration) · [Known limits](#known-limits) · [Credits](#credits)

**English** · [Français](README.fr.md)

</div>

---

## Why MinestomProTools

Building maps on Minestom without WorldEdit means placing every block by hand or writing one-off code. This fork brings the WorldEdit platform to Minestom and adapts it for the Gangui Creator mode, targeting Minestom 2026.07 and Java 25.

## What it does

- **WorldEdit platform implementation** for Minestom: the bridge between WorldEdit core (`worldedit-core` 7.2.12) and the Minestom server API.
- **Permission-aware commands**: command visibility follows the player's worldedit permission.
- **Shadow jar build**: `build` produces the shaded artifact through the Gradle shadow plugin, with `maven-publish` configured.

## Install

```bash
./gradlew build
```

Dependencies resolve from Maven Central, SpongePowered, JitPack and the EngineHub repo (`build.gradle`). Minestom, WorldEdit core, Guava and Configurate YAML are `compileOnly`: the host server provides them at runtime.

## How it works

```
WorldEdit core commands > platform bridge (src/main/java) > Minestom server
host server provides: Minestom, worldedit-core, guava, configurate-yaml
```

Sources live in `src/main/java`, resources in `src/main/resources`. Renovate keeps dependencies watched (`renovate.json`), Gitpod config is included for cloud workspaces.

## Configuration

No runtime configuration file in this repo: permissions and server wiring belong to the host Minestom server that embeds the platform.

## Known limits

- Some commands show up as soon as the player has the worldedit permission, without the other permissions. They still cannot be run without those permissions.
- The build file still carries the upstream baseline (Java 17 toolchain, pinned old Minestom commit): the Minestom 2026.07 / Java 25 adaptation is the fork's stated direction, check `build.gradle` for the current state before integrating.

## Credits

Fork of [Hypejet-Archive/MinestomWorldEdit](https://github.com/Hypejet-Archive/MinestomWorldEdit), originally CityWideMC/MinestomWorldEdit, listed on the [Minestom extension repository](https://minestom.net/repository/?id=CityWideMC/MinestomWorldEdit). All credit for the original platform implementation goes to the upstream authors.
