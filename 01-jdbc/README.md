# Football : projet de départ

Ce projet n'est pas une application, c'est un **point de départ**. Il contient de quoi faire
tourner un programme Java qui parle à PostgreSQL, et rien de plus. La base, elle, est
fournie : des clubs de football et leurs joueurs.

## Ce qui vous est fourni

| Fichier | Ce qu'il fait |
|---|---|
| `docker-compose.yml` | démarre PostgreSQL dans un conteneur, sur le port 5433 |
| `sql/01-football.sql` | crée les tables `team` et `player`, et les remplit : 6 clubs, 40 joueurs. Docker le joue tout seul au premier démarrage |
| `src/main/java/data/Database.java` | ouvre la connexion à la base. **La seule classe qui le fait**, et vous n'avez pas à la réécrire |
| `src/main/java/data/README.md` | comment fonctionne un `PreparedStatement`. **À lire avant d'écrire votre première opération** |
| `src/main/java/data/PlayerDao.java` | le DAO des joueurs. Aucune opération, seulement `readPlayer`, qui range une ligne de `player` dans un `Player` |
| `src/main/java/model/Player.java` | un joueur : une ligne de la table `player`, et sa méthode `describe()` |
| `src/main/java/Main.java` | le point d'entrée. À compléter |
| `pom.xml` | la dépendance du projet : le pilote JDBC PostgreSQL |

## Deux dossiers, une règle par dossier

| Dossier | Ce qu'il contient |
|---|---|
| `model` | vos classes `Player`, `Team`… Une ligne de la base devient un objet, qui s'affiche par sa méthode `describe()`. **Aucun SQL dedans** |
| `data` | la connexion à la base, et vos **DAO**. **Tout le SQL est là, et uniquement là** |

**Un DAO** (Data Access Object, objet d'accès aux données) est la classe qui porte tout le
SQL d'une table : `PlayerDao` pour `player`, `TeamDao` pour `team`. Le reste du programme
lui demande des objets, `playerDao.findAll()`, et ne voit jamais une requête. C'est le
rôle qu'avait le repository de vos héros en J7 et J8.

## Démarrer

**1. Démarrez la base.** Docker Desktop doit tourner. À la racine du projet :

```
docker compose up -d
```

La première fois, Docker crée la base et joue `sql/01-football.sql`. Pour vérifier :

```
docker exec -it football-db psql -U football -d football
football=# SELECT count(*) FROM player;
```

`docker compose down -v`, puis `docker compose up -d` : la base repart de zéro.

**2. Renseignez votre connexion.** Copiez `config.properties.example` en
`config.properties`, à la racine du projet.

**`config.properties` n'est pas versionné**, il porte un mot de passe. Chacun·e a le sien
sur son poste. Sa copie d'exemple, elle, est dans le dépôt.

**3. Ouvrez le projet dans IntelliJ, et lancez `Main`.**

Le pilote JDBC est déclaré dans le `pom.xml` : Maven le télécharge au premier lancement.
Sans lui, le projet compile très bien et échoue au lancement sur
`No suitable driver found`.

Le programme affiche `=== Football ===`, et rien d'autre : votre première opération,
compter les joueurs, s'écrit à la fiche 0.
