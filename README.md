# Zombie Shooter — Top-Down shooter 2D

## Sommaire
- [Concept Général](#concept-général)
- [Gameplay](#gameplay)
    - [Objectifs du joueur](#objectifs-du-joueur)
    - [Système de vies--dégâts](#système-de-vies--dégâts)
    - [Système de combat](#système-de-combat)
- [Système d’ennemis](#système-dennemis)
- [Types d’ennemis](#types-dennemis)
- [Technologies utilisées](#technologies-utilisées)
- [Tests](#tests)
- [Lancer le projet](#lancer-le-projet)
- [Roadmap](#roadmap)
- [Documentation Notion](#documentation-notion)
- [Crédits](#crédits)

<span>
  <img src="./assets/images/background.png" width="1920" alt="menu-d'accueil" title="hover text">
</span>

**Zombie Shooter** est un jeu d’action 2D en vue du dessus (*top-down shooter*), inspiré des modes “zombie survivor”.  
Le joueur traverse **9 cartes** envahies par des hordes de créatures variées, avec pour objectif d’éliminer tous les ennemis pour progresser à la carte suivante.

Développé en **Java** avec **LibGDX**.


## Concept Général

Le joueur évolue sur différentes maps dans une ambiance sombre et menaçante.  
Chaque carte propose ses propres types d’ennemis et niveaux de difficulté.

**Objectif :**  
Éliminer tous les monstres présents sur chaque map afin d'avancer jusqu’à la dernière.




## Gameplay

### Objectifs du joueur
- Éliminer tous les ennemis sur chaque carte.
- Survivre jusqu’à la dernière map.
- Obtenir le meilleur score selon :
    - nombre d’ennemis éliminés
    - temps restant
    - manches complétées

## Système de vies & dégâts
- Le joueur commence avec une quantité de vie déterminée par le personnage choisi.
- Chaque ennemi inflige un nombre de dégâts spécifique en cas de collision.
- Si la vie atteint 0 → **Game Over**.

---

## Système de combat
- L’arme du joueur dépend du personnage sélectionné.
- Munitions illimitées.
- Tir avec le clic gauche.
- Chaque ennemi éliminé rapporte des points.

---

## Système d’ennemis

Les ennemis apparaissent en fonction :
- de la map
- de la manche
- de paramètres de difficulté

**Comportement général :**
- Spawn aléatoire sur la carte
- Déplacement direct vers le joueur
- Contact = dégâts dépendant de l’ennemi
- Les vagues montent en difficulté (ennemis plus rapides, plus résistants…)

---

## Types d’ennemis
Des ennemis variés, chacun avec ses propres statistiques :

### Zombie (ennemi de base)
- Santé : 100
- Vitesse : 100
- Attaque : 20


### Vagabond (rapide et agressif)
- Santé : 20
- Vitesse : 40
- Attaque : 20


### Loup-Garou (ennemi élite)
- Santé : 200
- Vitesse : 100
- Attaque : 30


## Technologies utilisées

- **Java 17**
- **LibGDX** (rendu 2D, gestion assets, inputs, audio)
- **Gradle**
- Outils graphiques : Canva

## Tests

Le projet inclut une suite de tests unitaires JUnit 5 pour garantir la stabilité des mécaniques du jeu.

Tests couverts :
- Comportement et déplacement des ennemis (IA de poursuite)
- Gestion des états (Idle, Run, Attack…)
- Système de collisions via des hitbox simulées
- Logique interne isolée grâce à des mocks (ex : `MockEnemy`, `FakeMap`)

Pour exécuter les tests :

```bash
./gradlew test
````
---

## Lancer le projet

### Prérequis
- Java 17+
- Gradle (inclus si tu utilises le wrapper)

### Exécution
```bash
./gradlew desktop:run
```

### Roadmap

- Ajout d’un système de boss

- Système de compétences / power-ups

- Mode infini

- Interface améliorée

### Documentation Notion
Pour accéder au GDD, à l'organisation du projet et aux documents internes :
**https://boggy-individual-96d.notion.site/Zombie-Shooter-2a17a11d37aa802da4c7cd1b429a311e?pvs=73**

### Crédits

Développement : Guillaume, Pierre et Michaël

Sprites : https://craftpix.net/

Référence artistique : Hotline Miami, Dead Ops Arcade


