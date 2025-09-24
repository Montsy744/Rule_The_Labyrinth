# Analyse - Projet Labyrinthe

Cette partie du projet a pour but de **stocker et générer le rapport de l'analyse** du projet global de jeu de Labyrinthe.

## Structure des dossiers

```
Analyse/
├─ markdown/
│ └─ rapport.md # Rapport écrit en Markdown
├─ yaml/
│ └─ style-rapport.yaml # Fichier YAML pour la mise en forme du rapport PDF
├─ rapport.pdf
└─ README.md # Ce fichier
```
### Explications :

- `markdown/rapport.md` : contient le rapport principal en format Markdown.  
- `yaml/style-rapport.yaml` : contient la configuration de style pour Pandoc (marges, polices, titres…).  

---

## Génération du rapport PDF

Pour générer le rapport au format PDF depuis le Markdown, utiliser la commande suivante :

```bash
pandoc ./markdown/rapport.md -o ./rapport.pdf --metadata-file=./yaml/style-rapport.yaml
```

### Explications :
- `./markdown/rapport.md :` chemin vers le fichier source Markdown.

- `./rapport.pdf :` nom du fichier PDF généré.

- `--metadata-file=./yaml/style-rapport.yaml :` applique le style défini dans le fichier YAML.

---

## Remarques

- Assurez-vous que Pandoc est installé sur votre machine avant d’exécuter la commande.
- Ce dossier est uniquement dédié à l'analyse du projet et à la génération du rapport PDF.