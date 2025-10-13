# I6_SAE3.3 - Labyrinthe – Projet SAE 3.03

## Projet universitaire – BUT Informatique – Université de Lille
> UE concernées :  
> - R3.02 Développement efficace (UE2)  
> - R3.03 Analyse (UE5 et UE6)  
> - R3.04 Qualité de développement (UE1, UE2, UE6)

---

## Présentation

Ce projet consiste à développer un **jeu de labyrinthe** dans lequel un joueur doit atteindre la sortie en fonction de différents paramètres. Le jeu propose deux **modes de jeu** (mode libre et mode progression) avec des **défis variés** et une **difficulté évolutive**.

Le labyrinthe est représenté sous forme de **grille rectangulaire** composée de cellules séparées par des murs. Il est généré aléatoirement tout en garantissant qu’un **chemin entre l’entrée et la sortie existe toujours**.

---

## Modes de jeu

### Mode libre
- Le joueur choisit :
  - La **taille** du labyrinthe (Largeur, Hauteur)
  - Le **pourcentage de murs**
- L’objectif est de sortir du labyrinthe sans condition particulière.

### Mode progression
- Le joueur est identifié par un **nom** et une **étape maximale atteinte**.
- Chaque étape contient **3 défis** (facile, moyen, difficile) avec des contraintes croissantes :
  - Pourcentage de murs (ex : 20%, 30%, 50%)
  - Taille du labyrinthe
  - Visibilité limitée (à partir de l’étape 3)
- Le joueur doit réussir **au moins un défi par étape** pour débloquer la suivante.
- Un **score** est calculé selon les réussites, les essais et l’efficacité du parcours.

---

## Structure du projet

```bash
labyrinthe/
├── Analyse/                                      # Documents d'analyse
│   ├── rapport.pdf                               # Rapport principal
│   └── markdown/                                 # Dossier contenant les notes et fichiers .md
│
├── src/                                          # Code source principal
│   ├── main/                                     # Dossier main
│   │   └── java/                                 # Dossier Java
│   │       └── fr.univlille.iut.sae.labyrinthe/  # package du projet
│   │           ├── controler/                    # Dossier de classe qui lie la vue et le model
│   │           ├── model/                        # Dossier de classe des méthode du jeu
│   │           ├── vue/                          # Dossier de classe de l'affichage
│   │           └── Main.java                     # classe de lancement du jeu
│   │
│   ├── tests/                                    # Tests unitaires
│   ├── docs/                                     # Documentation technique et fonctionnelle
│   ├── assets/                                   # Éventuels fichiers visuels ou de configuration
│   ├── README.md                                 # Documentation du projet dev
│   └── suivi.md                                  # Fichier de suivi du projet
│
└── README.md                                     # README principal (vue d'ensemble projet)

```

### Fonctionnalités principales

- Génération aléatoire de labyrinthes avec :
  - Taille personnalisée
  - Pourcentage de murs défini
  - Chemin garanti entre l’entrée et la sortie
- Affichage du labyrinthe en console ou interface (selon avancement)
- Deux modes de jeu complets
- Suivi et sauvegarde de la progression du joueur
- Calcul et affichage de statistiques et scores
- Mode à vision limitée (étape 3)
- [À venir] Autres défis dans le jalon 2

---

## Tests

Des tests sont fournis pour valider :

- La génération de labyrinthes valides
- L'existence d’un chemin entre entrée et sortie
- Les règles de progression du joueur
- Les règles de visibilité


---

## Équipe projet

| Nom               | 
|-------------------|
| Hugo Straseele    |
| Valentino Paganin |
| Martin Morenvillé |
| Sewan Hamida      |

> Chaque membre participe au développement global et à la réflexion sur les défis.

---

## Technologies

- **Langage :** Java
- **Librairies utilisées :**
  - `random` pour la génération
  - `Java.unit` pour les tests
- **Environnement recommandé :** VS Code

---

## Livrables

🔹 **Jalon 1**  
- Implémentation du mode libre  
- Implémentation des 2 premières étapes du mode progression  
- Génération des labyrinthes avec pourcentage de murs  
- Navigation du joueur dans le labyrinthe  

🔹 **Jalon 2 (à venir)**  
- Étapes supplémentaires avec nouvelles contraintes  
- Interface graphique ? (optionnel)  
- Sauvegarde avancée et statistiques  

🔹 **Rendu final**  
- Code complet et documenté  
- README final  
- Dossier d’analyse  
- Soutenance en semaine 48  

---

## Notes pédagogiques

Ce projet vise à mettre en œuvre :

- Des bonnes pratiques de développement (R3.02)
- Des capacités d’analyse et de conception de solutions (R3.03)
- Une approche qualité : code clair, maintenable, testé (R3.04)

Il s'inscrit dans une logique de travail en équipe agile, avec deux jalons de rendu et une soutenance finale.

---
## Lancer le projet
```bash
# pour compiler le projet 
javac -d target -sourcepath src src/main/java/fr/univlille/iut/sae/labyrinthe/**/*.java

#pour le lancer
java -cp target main.java.fr.univlille.iut.sae.labyrinthe.model.Labyrinth
---

## Licence

Projet réalisé dans un cadre universitaire – non destiné à une utilisation commerciale.
