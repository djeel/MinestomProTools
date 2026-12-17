<div align="center">

# MinestomProTools

**Les outils WorldEdit pour Minestom, adaptés au mode Creator.**

Backend Pro Tools du mode Creator Gangui (combats) : une implémentation de la plateforme WorldEdit pour le serveur Minestom, pour que les builders aient les commandes classiques de sélection et d'édition dans un serveur Minestom.

![Java](https://img.shields.io/badge/Java-Gradle-000000?style=flat-square&logo=openjdk&logoColor=white)
![Minestom](https://img.shields.io/badge/Minestom-extension-7C3AED?style=flat-square)
![WorldEdit](https://img.shields.io/badge/WorldEdit-core%207.2.12-7C3AED?style=flat-square)
![Fork](https://img.shields.io/badge/fork-Hypejet--Archive%2FMinestomWorldEdit-7C3AED?style=flat-square)

[Pourquoi MinestomProTools](#pourquoi-minestomprotools) · [Ce que ça fait](#ce-que-ça-fait) · [Installation](#installation) · [Comment ça marche](#comment-ça-marche) · [Configuration](#configuration) · [Limites connues](#limites-connues) · [Crédits](#crédits)

[English](README.md) · **Français**

</div>

---

## Pourquoi MinestomProTools

Builder des maps sur Minestom sans WorldEdit, c'est poser chaque bloc à la main ou écrire du code jetable. Ce fork amène la plateforme WorldEdit sur Minestom et l'adapte au mode Creator Gangui, avec Minestom 2026.07 et Java 25 en cible.

## Ce que ça fait

- **Implémentation de la plateforme WorldEdit** pour Minestom : le pont entre WorldEdit core (`worldedit-core` 7.2.12) et l'API serveur Minestom.
- **Commandes sensibles aux permissions** : la visibilité des commandes suit la permission worldedit du joueur.
- **Build shadow jar** : `build` produit l'artefact shaded via le plugin Gradle shadow, `maven-publish` configuré.

## Installation

```bash
./gradlew build
```

Les dépendances viennent de Maven Central, SpongePowered, JitPack et du repo EngineHub (`build.gradle`). Minestom, WorldEdit core, Guava et Configurate YAML sont en `compileOnly` : le serveur hôte les fournit au runtime.

## Comment ça marche

```
commandes WorldEdit core > pont plateforme (src/main/java) > serveur Minestom
le serveur hôte fournit : Minestom, worldedit-core, guava, configurate-yaml
```

Sources dans `src/main/java`, ressources dans `src/main/resources`. Renovate surveille les dépendances (`renovate.json`), config Gitpod incluse pour les workspaces cloud.

## Configuration

Aucun fichier de configuration runtime dans ce repo : permissions et câblage serveur appartiennent au serveur Minestom hôte qui embarque la plateforme.

## Limites connues

- Certaines commandes apparaissent dès que le joueur a la permission worldedit, sans les autres permissions. Elles restent inexécutables sans ces permissions.
- Le fichier de build porte encore la base upstream (toolchain Java 17, vieux commit Minestom épinglé) : l'adaptation Minestom 2026.07 / Java 25 est la direction annoncée du fork, vérifier `build.gradle` pour l'état actuel avant intégration.

## Crédits

Fork de [Hypejet-Archive/MinestomWorldEdit](https://github.com/Hypejet-Archive/MinestomWorldEdit), à l'origine CityWideMC/MinestomWorldEdit, listé sur le [repository d'extensions Minestom](https://minestom.net/repository/?id=CityWideMC/MinestomWorldEdit). Tout le crédit de l'implémentation originale revient aux auteurs upstream.
