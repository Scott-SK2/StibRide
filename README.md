```markdown

# 🚇 STIBRide

**STIBRide** est une application JavaFX permettant de rechercher le chemin le plus court entre deux stations du réseau de la STIB (Bruxelles), et de gérer des trajets favoris.

Développée en Java avec JavaFX, cette application utilise une base de données SQLite embarquée et applique une architecture **MVP (Model - View - Presenter)** claire et modulaire.

---

## Fonctionnalités

- Recherche du **chemin le plus court** entre deux stations via l’algorithme de Dijkstra.
- Ajout, mise à jour et suppression de **trajets favoris**.
- Affichage des stations et des favoris dans des tableaux dynamiques.
- Connexion à une base de données SQLite pour stocker les favoris.
- Interface graphique intuitive construite avec FXML et JavaFX.

---

## Technologies utilisées

- Java 13+
- JavaFX 13
- Maven
- SQLite (via `sqlite-jdbc`)
- ControlsFX (`SearchableComboBox`)
- JUnit 5 & Mockito (pour les tests)

---

## Architecture du projet

Le projet suit une organisation claire en packages :

src/
├── stib/
│ ├── config/ # Configuration de l'application (fichier .properties)
│ ├── dao/ # Accès direct à la base de données (SQLite)
│ ├── dto/ # Objets de transfert de données
│ ├── model/ # Logique métier + algorithme de Dijkstra
│ ├── repository/ # Abstraction DAO avec pattern Repository
│ ├── view/ # Interface graphique (FXML Controller + MainApp)
│ └── MainApp.java # Point d'entrée de l'application
resources/
├── fxml/ # Fichier FXML de l’interface
├── images/ # Images utilisées dans l'UI
├── config/ # Fichier config.properties
├── data/sqlite/ # Base de données stibStations.db


---

## Lancement du projet (via Maven)

### Prérequis

- Java JDK 13 ou supérieur
- Maven installé

### Cloner le projet

```bash
(Cloner le depot)
cd stibride

## Structure minimale attendue
Vérifie que les fichiers suivants sont présents :

.
├── pom.xml
├── src/
├── resources/
│   ├── config/config.properties
│   └── data/sqlite/stibStations.db

## Lancer l’application
Utilise la commande suivante avec le plugin JavaFX Maven :

mvn clean javafx:run

Cela :

Compile le projet
Résout les dépendances
Lance automatiquement la classe stib.view.MainApp

##  Contenu du fichier config.properties
# Application metadata
app.name=STIB
app.version=1.0
app.author=G55284

# Database path (relative to project root)
db.url=data/sqlite/stibStations.db
db.user=
db.password=

* Vous pouvez adapter le chemin de la base selon ta machine si nécessaire.

## Notes techniques

- L'algorithme de Dijkstra est utilisé pour le calcul du plus court chemin entre deux stations.
- Les interactions entre l'interface graphique (FXML) et les données sont gérées via le pattern Observer, assurant une mise à jour dynamique.
- Les Favoris sont enregistrés dans la base SQLite via des DAO + Repository.
- Presenter agit comme pont entre le Model et la View.

##  Auteur
Scott (G55284)

## Tests

Le projet contient des dépendances pour JUnit 5 et Mockito. Tu peux lancer les tests avec :

mvn test
