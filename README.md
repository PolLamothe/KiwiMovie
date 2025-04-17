# dev.mobile.sae.souchet.lamothe

**Kiwi Movie**

## Installations :

Il vous faudra ajouter votre clée d'API dans le fichier `local.properties (dans Gradle Scripts) :

*Pour créer une clée d'API : https://developer.themoviedb.org/docs/getting-started*

```
API_KEY="VOTRE CLEE"
```

Vous devrez également télécharger les dépendances avec gradle sync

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
- Ajouter/Supprimer le film des favoris (stockage persistant)

<details><summary><h3>Cahier des charges</h3></summary>

Votre application devra :

- récupérer des données sur `https://www.themoviedb.org/` ;
- proposer (à minima) 3 activités différentes (une page de recherche/paramétrage, une page d'affichage dans une `ListView`, une page "vue détaillée", ...) ;
- utiliser des `ListView` *personnalisées* ;
- comporter des classes de données (`Film`, ...) correspondant à la partie modèle de votre application, ainsi qu'une classe _DAO_ chargée de la sérialisation/desérialisation JSON ;
- afficher des images téléchargées dynamiquement.

De plus, votre application pourra démontrer l'usage d'*aspects* du développement android non-abordés dans les tutoriels. Quelques exemples : 

- tri des résultats ; ✅
- basculement portait/paysage ;
- gestion des locales (EN, FR) ; ✅
- utilisation de `Fragments` ; ✅
- géolocalisation + cartes ;
- persistance des données ; ✅
- etc.

</details>

## Consignes rendu

**Date de rendu vendredi 18 avril**

- votre code sera récupéré via *votre* dépôt Git *uniquement* ;
- vous indiquerez dans `README.md` toutes les indications nécessaires au déploiement et au fonctionnement de votre application ;
- votre code sera re-compilé, puis déployé sur la machine de l'enseignant en charge de votre recette ;
- assurez-vous également que votre code puisse également être compilé/déployé sur une machine de l'IUT.

## Ressources :

+ [Lien consignes SAE](https://gitlab.univ-nantes.fr/iut.info2.dev.mobile/dev.mobile.sae)
+ [TMDB API Reference](https://developer.themoviedb.org/reference/intro/getting-started)


![logo](assets/minimalist.png)
