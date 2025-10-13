---
title: Rapport d'Analyse de la sae du jeu de labyrinthe
subtitle: Groupe I6
author: Hugo STRASEELE, Valentino PAGANIN, Martin MORENVILLE, Sewan HAMIDA 
date: 2025
header-includes:
  - \usepackage{float}
  - \let\origfigure\figure
  - \let\endorigfigure\endfigure
  - \renewenvironment{figure}[1][H]{\origfigure[H]}{\endorigfigure}
---

# Équipe et organisation du travail

- Martin Morenvillé : 
    - Création du diagrame de cas d'utilisation 
    - Création des vue figma disponible dans le rapport

- Hugo Straseele : 
    - Création du diagrame de classe

- Valentino Paganin : 
    - Création des fiches descriptives

- Sewan Hamida : 
    - Absent

---

# Cas d’utilisation

## Diagramme de cas d'utilisation : 

![Diagramme de cas d'utilisation](./markdown/asset/diagrame_de_cas_d_utilisation.png)

---

## Fiches descriptives : 

---

### Lancer en mode progression

- **Système :** RTL - Rule The Labyrinth  
- **CU (Cas d’Utilisation) :** Lancer en mode progression  
- **Acteur Principal :** Joueur  
- **Acteur Secondaire :** Système  
- **Déclencheur :** X  
- **Précondition :** Le joueur est dans le menu principal  
- **Garantie en cas de succès :** Le joueur crée son profil et sa partie se lance en mode progression  
- **Garantie minimale :** Rien ne se passe  

- **Scénario nominal :**    
    1. Le joueur sélectionne “Lancer en mode progression” dans le menu principal  

    ![Prototype de la page d’accueil](./markdown/asset/Ecran_acceuil.png){ width=40% }

    2. Le système affiche un menu avec des champs à remplir (Pseudo, mot de passe, confirmer mot de passe)  

    ![Prototype du login](./markdown/asset/Ecran_login.png){ width=40% }

    3. Le joueur remplit les champs, puis valide  
    4. Le système vérifie la cohérence des données  
    5. Le système crée un profil pour la session de ce joueur avec les données  

    ![Profil du joueur](./markdown/asset/Profil.png){ width=40% }

    6. Le joueur est connecté à ce profil  

    ![Mode progression](./markdown/asset/Mode_progressif.png){ width=40% }

- **Scénario alternatif :**  

    - **A1.**
    
        1. 4 → Le mot de passe et la confirmation ne correspondent pas, ou des champs sont vides/invalides  

        ![Login erronées](./markdown/asset/login_erronées.png){ width=40% }

        2. Le système reste sur le menu, mais indique que les données sont erronées  

    - **A2.**
    
        1. 3 → Le joueur clique sur Annuler  

        ![Annuler](./markdown/asset/Ecran_login.png){ width=40% }

        2. Le système ferme le menu de connexion et remet le menu principal  

        ![Menu principal](./markdown/asset/Ecran_acceuil.png){ width=40% }

---

### Charger un profil

- **Système :** RTL - Rule The Labyrinth  
- **CU (Cas d’Utilisation) :** Charger un profil  
- **Acteur Principal :** Joueur  
- **Acteur Secondaire :** Système  
- **Déclencheur :** X  
- **Précondition :** Il existe un profil existant auquel le joueur peut se connecter  
- **Garantie en cas de succès :** Le joueur récupère le profil ainsi que la progression associée  
- **Garantie minimale :** Rien ne change  

- **Scénario nominal :**  
    1. Le joueur sélectionne “Charger un profil” dans le menu principal  

    ![Menu principal](./markdown/asset/Ecran_acceuil.png){ width=40% }

    2. Le système affiche un menu avec des informations à entrer (pseudo, mot de passe)  

    ![Écran de connexion pour profil](./markdown/asset/Ecran_login.png){ width=40% }

    3. Le joueur remplit les champs, puis valide  
    4. Le système vérifie les informations  
    5. Le joueur charge les données associées au profil auquel il s’est connecté  

    ![Chargement du profil](./markdown/asset/Profil.png){ width=40% }

- **Scénario alternatif :**  

    - **A1.**
        1. 4 → Les informations ne sont pas correctes  
        2. Le système reste sur le même menu de connexion, mais indique que les informations sont erronées  

        ![Erreur de connexion](./markdown/asset/login_erronées.png){ width=40% }

    - **A2.**
        1. 3 → Le joueur clique sur Annuler  
        2. Le système ferme le menu de connexion et remet le menu principal  

        ![Retour au menu principal](./markdown/asset/Ecran_acceuil.png){ width=40% }

---

### Se déplacer dans le labyrinthe

- **Système :** RTL - Rule The Labyrinth  
- **CU (Cas d’Utilisation) :** Se déplacer dans le labyrinthe  
- **Acteur Principal :** Joueur  
- **Acteur Secondaire :** Système  
- **Déclencheur :** X  
- **Précondition :** Le joueur est dans une partie, dans un labyrinthe  
- **Garantie en cas de succès :** Le joueur avance dans le labyrinthe  
- **Garantie minimale :** Le joueur ne bouge pas, rien ne change  

- **Scénario nominal :**  
    1. Le joueur appuie sur une des touches qui déclenche un mouvement  
    2. Le système vérifie que l’action est possible  
    3. Le système effectue le mouvement, on voit le joueur bouger selon l’action demandée  

    ![Labyrinthe - déplacement du joueur](./markdown/asset/Labyrinthe_deplacement.png){ width=40% }

- **Scénario alternatif :**  

    - **A1.**
        1. 2 → Le système remarque que l’action n’est pas possible  
        2. Le joueur ne bouge pas  

        ![Mur bloquant dans le labyrinthe](./markdown/asset/Labyrinthe.png){ width=40% }

---

### Afficher la progression

- **Système :** RTL - Rule The Labyrinth  
- **CU (Cas d’Utilisation) :** Afficher la progression  
- **Acteur Principal :** Joueur  
- **Acteur Secondaire :** Système  
- **Déclencheur :** X  
- **Précondition :** Le joueur est connecté sur un profil en mode progression et se situe dans un labyrinthe  
- **Garantie en cas de succès :** Le menu de progression s’affiche correctement  
- **Garantie minimale :** Rien ne se passe  

- **Scénario nominal :**  
    1. Le joueur appuie sur la touche associée à l’ouverture du menu  
    2. Le système affiche le menu où la progression est indiquée  

    ![Menu de progression](./markdown/asset/Menu_progression.png){ width=40% }

    3. Le joueur appuie pour fermer le menu  
    4. Le système réaffiche le labyrinthe avec le joueur à la position où il était  

    ![Retour au labyrinthe](./markdown/asset/Labyrinthe.png){ width=40% }

- **Scénario alternatif :**  

    - **A1.**
        1. 3 → Le joueur choisit de changer de niveau et/ou difficulté  
        2. Le système demande une confirmation  
        3. Le joueur confirme  
        4. Le système affiche le labyrinthe souhaité, avec le joueur au début  

        ![Changement de niveau](./markdown/asset/Changement_niveau.png){ width=40% }

---

# Diagramme de classes

![Diagramme de classe](./markdown/asset/DiagrammeDeclasse.png)
