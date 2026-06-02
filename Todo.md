# Gestion Stockage - ToDo List

## Base de données
- [x] Créer la table `typeGestions` avec les champs suivants :
  - `id` (INT, PRIMARY KEY, AUTO_INCREMENT)
  - `nom` (VARCHAR(255))

## Modeles, DAO, Service

### Les modeles
- [x] Créer la classe `TypeGestion` avec les champs suivants :
  - `id` (int)
  - `nom` (String)

### Les DAO
- [x] Créer la classe `TypeGestionDAO` avec les méthodes suivantes :
  - `List<TypeGestion> getAll()`
  - `TypeGestion getById(int id)`
  - `void save(TypeGestion typeGestion)`
  - `void update(TypeGestion typeGestion)`
  - `void delete(int id)`

## Les vues
- [x] Créer la classe `EtatStocDetailFenetre` et la classe `EtatStocDetail` pour afficher le detail de l'état du stock d'un article (juste les detail affichant d'où ils proviennent)
    - date

    ### Ses fonctionnalitées
    - [x] appel `ArticleService.getByArticle()` pour avoir l'id de l'article