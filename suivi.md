---
title: SAE S3.02 -- Développement d'applications
subtitle: Groupe I6_SAE3.3
author: Hugo Straseele, Valentino Paganin, Martin Morenville, Sewan Hamida 
date: 2025
---

# Semaine 1 et 2

Durant ces premières semaines, nous avons entamé la **phase d’analyse** du projet.  
L’accent a été mis sur la réalisation du **diagramme de cas d’utilisation** ainsi que sur les **fiches descriptives** demandées par Mme Boneva.  

## Contributions de l’équipe

- **Hugo Straseele :**  
  - Rédaction des premiers **README**  
  - Contribution au **rapport du projet d’analyse**  
  - Participation aux **fiches descriptives**  
  - Écriture des premières **classes Java**  
  - Participation à la création du **diagramme de classes**  

- **Valentino Paganin :**  
  - Réalisation des **fiches descriptives**  
  - Contribution aux **prototypes d’interface**  
  - Participation à la création du **diagramme de classes**  

- **Martin Morenville :**  
  - Conception du **diagramme de cas d’utilisation**  
  - Contribution aux **prototypes d’interface**  
  - Participation à la création du **diagramme de classes**  

- **Sewan Hamida :**  
  - Absent ces semaines - justifié

***

# Semaine 3

Durant cette troisième semaine, nous avons terminé la **phase d’analyse** du projet pour ensuite commencer la **phase de développement**.

## Contributions de l’équipe

- **Hugo Straseele :**
  - Participation à la modification du **diagramme de classes** suite au retour du professeur.  
  - Commencement du modèle **Progression et Joueur**  
  - Mise en place de **l’architecture MVC**  
  - Création des fichiers **.fxml** avec **SceneBuilder**

- **Valentino Paganin :**
  - Participation à la modification du **diagramme de classes** suite au retour du professeur.  
  - Commencement du modèle **Labyrinth**  
  - Développement du premier **algorithme de création de labyrinthe**

- **Martin Morenville :**
  - Participation à la modification du **diagramme de classes** suite au retour du professeur.  
  - Design Figma des **prototypes d’interface**  
  - Création des classes de **test**

- **Sewan Hamida :**
  - Absent cette semaine - justifié

***

# Semaine 4

Durant cette quatrième semaine, nous nous sommes répartis le travail entre le modèle, la vue, le contrôleur et les tests.

## Contributions de l’équipe

- **Hugo Straseele :**
  - Création du code de l’**algorithme de fusion de chemins** pour créer des labyrinthes  
  - **Fix** des problèmes liés au modèle (nom de classe invalide, mauvais import, mauvais typage ou mauvaise visibilité)

- **Valentino Paganin :**
  - Séparation distincte entre **les Controllers & les Views**  
  - Ajout de petits **"todo"** dans certains **controllers**

- **Martin Morenville :**
  - Création de classes de **test**

- **Sewan Hamida :**
  - Développement de la **vue** en JavaFX et FXML

***

# Semaine 5

Durant cette cinquième semaine, nous nous sommes de nouveau répartis le travail entre le modèle, la vue, le contrôleur et les tests.

## Contributions de l’équipe

- **Hugo Straseele :**
  - Affichage du labyrinthe dans la **vue**  
  - Participation à la **modification de la taille** du lab depuis la vue  
  - Code pour **déplacer le joueur**  
  - Code pour pouvoir **choisir le pourcentage de murs** du lab  
  - Code pour pouvoir changer de vue : choix entre vue complète ou vue fenêtre  
  - Ajout de style sur certaines pages

- **Valentino Paganin :**
  - Participation à la **modification de la taille** du lab depuis la vue  
  - Indication des tâches restantes pour le reste de l’équipe  
  - Résolution de bugs  
  - Crash test + prévention de bugs  
  - Code pour faire passer le player entre les pages fxml

- **Martin Morenville :**
  - Création de tests pour que la couverture des modèles soit meilleure  
  - Résolution de **bugs sur les tests**  
  - Code de **sérialisation** du joueur

- **Sewan Hamida :**
  - **Amélioration du déplacement** sur le labyrinthe  
  - **Résolution de bugs** sur la vue, on ne peut plus traverser les murs  
  - Ajout de l’étape 3, sa vue, etc.  
  - Correction de problèmes de sauvegarde d’étapes

***

# Semaine 6

Durant cette sixième semaine, nous nous sommes concentrés à appliquer les conseils d’implémentation que M. Claviez nous avait fournis lors de notre TP de la semaine précédente.

## Contributions de l’équipe

- **Hugo Straseele :**
  - Propreté du code en retirant ce qui est inutile  
  - Code pour rendre le déplacement du joueur faisable avec le design pattern **Observable/Observateur**  
  - Ajout de CSS  
  - Transformation de **Cellule.java** en une interface avec plusieurs petites classes dans un sous-package *cellule* et correction des bugs liés à cette transformation

- **Valentino Paganin :**
  - En vacances

- **Martin Morenville :**
  - En vacances

- **Sewan Hamida :**
  - En vacances

***

# Semaine 7

Durant cette semaine nous nous sommes notamment concentré sur la réalisation du code des steps 4,5, 6. Nous avons aussi commencé la réalisation de petit easter egg.

## Contributions de l’équipe

- **Hugo Straseele :**
  - Coup de propre donné au code qui n'avait pas été néttoyé la semaine d'avant.
  - Code pour les steps 4 et 5
  - Ajout de design et de nouveau assets pour de future design
  - Code de l'affichage d'une vue brouiller qui se dévoile au fur et a mesure des déplacement
  - Création des designe des murs, du joueur, des chemins et de la sortie.

- **Valentino Paganin :**
  - Correction sur les pages ne s'affichant pas correctement en plein écran fenêtré
  - Création d'une classe pour jouer des fichiers audio

- **Martin Morenville :**
  - Modiff des test par rapport au modiff du model de cellule
  - Ajout de test pour l'audio 

- **Sewan Hamida :**
  - Ajout de l'affichage en mode carte sur l'étape 6, vue qui se met à jour avec les déplacements du joueur
  - Ajout du css sur le menu "Charger Profil"

***

# Semaine 8

## Contributions de l’équipe

- **Hugo Straseele :**
  - refactorisation de nos code
  - v2 du code pour choisir son perso
  - Code pour avoir des items et des obstacles dans le jeux (model)
  - Création de design pour les obstacles et les coffres

- **Valentino Paganin :**
  - Création d'une classe pour récupérer les images + facilement
  - Résolution d'un bug mineur avec l'affichage de la map (fin invisible)
  - Modification de la classe pour joeur des fichiers audio (fonctionnelle désormais)

- **Martin Morenville :**
  - v1 du code pour choisir son perso
  - Ajout de test pour les items 

- **Sewan Hamida :**
  - ajout de tests de logique, de victoire, et de déblocage des niveaux
  - correction de bugs, blocage du joueur à la fin d'un niveau

***

# Semaine 9

## Contributions de l’équipe

- **Hugo Straseele :**
  - Code pour avoir des items et des obstacles dans le jeux (view & model)
  - Ecriture du rapport de la sae
  - Test du temps de génération de chaque type de génération de Maze.

- **Valentino Paganin :**
  - Modifications mineures sur AudioPlayer (meilleure gestion du chemin fichier)
  - Ajout et Implémentation de nouveaux fichiers sonores mp3
  - Mise au point des derniers éléments à implémenter
  - Ajout Limite de temps pour la Step 4
  
- **Martin Morenville :**
- Ajout du changement de niveau automatique après avoir terminé un niveau (supprimer)
- Correction des problèmes de la sérialisation 
- Ajout de test pour le coverage pour AudioPlayer, Player et FontController

- **Sewan Hamida :**
- réglage de tests pour la validation des pipelines
- ajout du score de joueur, et application dans les différentes vues
- 

***