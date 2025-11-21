# I6_SAE3.3 – Labyrinthe  
### Projet universitaire – SAE 3.03  
**BUT Informatique – Université de Lille**

> **Unités d’enseignement concernées :**  
> - R3.02 – Développement efficace (UE2)  
> - R3.03 – Analyse (UE5 & UE6)  
> - R3.04 – Qualité du développement (UE1, UE2 & UE6)

---

## Présentation

Ce projet consiste à développer un **jeu de labyrinthe** dans lequel le joueur doit atteindre la sortie selon différents paramètres.  
Deux **modes de jeu** sont proposés : un **mode libre** et un **mode progression**, chacun offrant des **défis variés** et une **difficulté évolutive**.

Le labyrinthe est généré sous forme de **grille rectangulaire** composée de cellules séparées par des murs.  
La génération est **aléatoire** tout en garantissant **l’existence d’un chemin entre l’entrée et la sortie**.

Dans le **jalon 2**, deux types de labyrinthes sont disponibles :
- **Labyrinthes aléatoires** : avec pourcentage de murs personnalisable
- **Labyrinthes parfaits** : où il existe un chemin unique entre toutes les cellules, caractérisés par la distance minimale entrée-sortie

---

## 🕹️ Modes de jeu

### Mode libre
Le joueur peut définir :
- Le **type de labyrinthe** : aléatoire ou parfait
- La **taille** du labyrinthe (largeur et hauteur)
- Pour les labyrinthes **aléatoires** : le pourcentage de murs
- Pour les labyrinthes **parfaits** : la distance minimale entre l'entrée et la sortie
- Le **type de vue** souhaité

L'objectif est simplement d'atteindre la sortie, sans contrainte particulière.

---

### Mode progression
Le joueur est identifié par un **nom** et une **étape maximale atteinte**.  
Chaque étape comporte **trois défis** (facile, moyen, difficile) avec des contraintes croissantes :
- Pourcentage de murs (ex : 20 %, 30 %, 50 %)
- Taille du labyrinthe
- **Visibilité limitée** (à partir de l’étape 3)

Pour débloquer l’étape suivante, le joueur doit réussir **au moins un défi par étape**.

#### Nouvelles étapes (Jalon 2) :

**Étape 4 – Labyrinthes parfaits (vue totale)**
- Labyrinthes parfaits de taille réduite (ex : 7×10)
- Difficulté basée sur la **distance minimale** entrée-sortie
- Vue complète du labyrinthe

**Étape 5 – Labyrinthes parfaits (vue limitée)**
- Labyrinthes parfaits de grande taille
- **Vue à portée limitée** (varie selon le défi)
- Navigation plus complexe

**Étape 6 – Exploration et cartographie**
- Vue locale autour du joueur
- **Carte globale dynamique** :
  - Position du joueur affichée
  - Sortie et murs **non visibles** initialement
  - Mise à jour progressive lors de l'exploration
- Difficulté variable : distance entrée-sortie et portée de vue

---

## Structure du projet

```bash
labyrinthe/
├── Analyse/                                      # Documents d'analyse
│   ├── rapport.pdf                               # Rapport principal
│   └── markdown/                                 # Notes et fichiers Markdown
│
├── src/                                          # Code source
│   ├── main/
│   │   └── java/
│   │       └── fr.univlille.iut.sae.labyrinthe/
│   │           ├── controler/                    # Contrôleurs (liaison Vue/Modèle)
│   │           ├── model/                        # Modèle (logique du jeu)
│   │           ├── vue/                          # Vues (interface graphique)
│   │           └── Main.java                     # Point d’entrée du programme
│   │
│   ├── tests/                                    # Tests unitaires
│   ├── docs/                                     # Documentation technique
│   └── suivi.md                                  # Journal de suivi du développement
│
├── pom.xml                                       # Configuration Maven
├── players.dat                                   # Sauvegarde des profils joueurs
├── .gitignore                                    # Fichiers ignorés par Git
└── README.md                                     # Présentation générale du projet
```

---

## Fonctionnalités principales

- **Deux types de labyrinthes :**
  - **Aléatoires** : avec murs positionnés aléatoirement
  - **Parfaits** : chemin unique entre toutes les cellules
- **Système de cartographie dynamique** (étape 6) :
  - Exploration progressive du labyrinthe
  - Mise à jour en temps réel de la carte
- **Affichage du labyrinthe :**
  - En **console** (pour les tests)
  - En **JavaFX**, avec deux vues :
    - **Vue libre** : labyrinthe complet visible  
    - **Vue centrée** : affichage autour du joueur (fenêtre 3×3) + mini-carte du labyrinthe complet  
- **Deux modes de jeu complets** (libre & progression)  
- **Sauvegarde et suivi** de la progression du joueur  

---

## Tests

Des tests unitaires assurent la fiabilité du projet :
- Validation de la génération du labyrinthe  
- Vérification de l’existence d’un chemin entre entrée et sortie  
- Respect des règles de progression du joueur  
- Gestion de la visibilité et des contraintes

---

## Équipe projet

| Nom               | Rôle / Participation |
|-------------------|----------------------|
| **Hugo Straseele**    | Développement global & conception |
| **Valentino Paganin** | Développement & test |
| **Martin Morenvillé** | Analyse & interface |
| **Sewan Hamida**      | Défis & intégration |

> L’ensemble des membres a contribué à la réflexion et au développement collectif du projet.

---

## Technologies

- **Langage :** Java  
- **Bibliothèques :**
  - `java.util.Random` pour la génération aléatoire  
  - `org.junit` pour les tests unitaires  
- **Outils :**
  - **Maven** (compilation & exécution)
  - **JavaFX** (interface graphique)
  - **VS Code** (environnement recommandé)

---

## Livrables

### 🔹 Jalon 1 ✅
- Implémentation du mode libre (labyrinthes aléatoires)
- Implémentation des **3 premières étapes** du mode progression
- Génération de labyrinthes aléatoires (pourcentage de murs)
- Système de déplacement et de visibilité

### 🔹 Jalon 2 🚧
- Labyrinthes **parfaits** (chemin unique entre toutes les cellules)
- **Étapes 4, 5 et 6** du mode progression
- Système de **cartographie dynamique** (étape 6)
- Gestion de la **distance minimale** entrée-sortie
- Fonctionnalités originales (bonus/malus, nouveaux types de labyrinthes...)

### 🔹 Rendu final
- Présentation et soutenance du projet complet
- Démonstration des fonctionnalités avancées

---

## Objectifs pédagogiques

Ce projet permet de mettre en pratique :

- Les **bonnes pratiques de développement** (R3.02)  
- Les **capacités d’analyse et de conception** (R3.03)  
- La **qualité logicielle** : code clair, structuré, maintenable et testé (R3.04)

Le travail s’effectue en **équipe agile**, avec deux jalons de rendu et une **soutenance finale**.

---

## Lancer le projet (pensez à monter votre son promis c'est rigolo)

Le projet utilise **Maven** pour la compilation et l’exécution.

```bash
# Compiler le projet
mvn clean compile

# Lancer l’interface JavaFX
mvn clean javafx:run
```

---

## Licence

Projet réalisé dans le cadre du BUT Informatique à l’Université de Lille.  
**Usage pédagogique uniquement – non destiné à un usage commercial.**
