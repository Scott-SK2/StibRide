# Solutions partielles du TD sur le Repository

Deux dossier sont présents sur ce dépôt : 

- Version1
- Version2

## Le dossier Version1

Ce dossier contient une implémentation de la première version du pattern repository proposé dans le premier TD du cours **ANLL**.

## Le dossier Version2

Ce dossier contient les premières améliorations du pattern repository proposé dans le second TD du cours **ANLL**. On y trouve : 

- une gestion des exceptions `RepositoryException`
- une gestion de la clé des `DTO` : `public class Dto<K>`
- l’implémentation des tests unitaires
  - de la méthode `select` du `DAO`
  - de la méthode `get` du `Repository`

Les autres tests unitaires doivent être implémentés en exercice.