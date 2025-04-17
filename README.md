# dev.mobile.sae.souchet.lamothe

Groupe : Thomas Souchet, Pol Lamothe

## Présentation

Dans le cadre de la ressource R411, nous avons développé une application Android qui permet de rechercher des films avec l'API [TMDB](https://developer.themoviedb.org/reference/intro/getting-started).

## Installation :

Il vous faudra ajouter votre clée d'API dans le fichier `local.properties` (dans Gradle Scripts) :

*Pour créer une clée d'API : https://developer.themoviedb.org/docs/getting-started*

```
API_KEY="VOTRE CLEE"
```

Vous devrez ensuite télécharger les dépendances avec *gradle sync* et build le projet.

## Fonctionnalités :

### Main Activity :
- Consulter les catégorie de films suivant (utilisation de Fragments):
    - Disponible en ce moment
    - À venir
    - Populaire
    - Films ajoutés aux favoris
- Accéder à la page de recherche

### Search Activity :
- Filtrer les films selon les critères suivants :
    - Titre
    - Genre
    - Année de sortie
    - Réalisateur
- Input de genre et de réalisateur en auto-complete

### Result Activity :
- Consultation des films correspondant aux filtres
- Possibilités de trier selon les critères suivants :
    - Popularité
    - Année (croissant et décroissant)
- Pour chaque film :
    - Affichage du poster
    - Affichage du titre
    - Affichage de l'année de sortie

### Movie Activity :
- Affichage des informations suivantes :
    - Titre
    - Poster
    - Description
    - Date de sortie
    - Budget
    - Durée du film
    - Genres
    - Lieux de production (intent implicite vers Maps)
- Ajouter/Supprimer le film des favoris (stockage persistant)

### Autres fonctionnalités
- Gestion des locales (EN, FR) 
- Persistance des données avec les favoris

## Ressources :

+ [Lien consignes SAE](https://gitlab.univ-nantes.fr/iut.info2.dev.mobile/dev.mobile.sae)
+ [TMDB API Reference](https://developer.themoviedb.org/reference/intro/getting-started)

## Captures d'écran

### Home 

<img src="./assets/s-home.png" width="400"/>

### Search 

<img src="./assets/m-search.png" width="400"/>

### Results 

<img src="./assets/s-result.png" width="400"/>

### Movie 

<img src="./assets/s-movie.png" width="400"/>
