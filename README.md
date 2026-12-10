# 🗄️ Java Persistance

Exercices Java sur la persistance des données : SQL écrit à la main avec JDBC, puis ORM avec JPA / Hibernate, puis données reliées et testées.

## 📝 Description
*Exercices réalisés dans le cadre de la formation Concepteur Développeur d'Applications à Ada Tech School (spécialisation full-stack).*

Ce dépôt suit mon apprentissage de la persistance en Java. Chaque étape est un projet Maven indépendant, rangé dans son propre dossier, et fait pratiquer une notion précise.

## 📚 Exercices

| Thème | Exercice | Notions pratiquées |
|-------|----------|--------------------|
| JDBC | Football : clubs et joueurs interrogés en SQL écrit à la main | DAO, `PreparedStatement`, requêtes paramétrées, PostgreSQL dans Docker |
| JPA | Football : la même base, avec un ORM | Spring Boot, entité JPA, repository Spring Data, injection de dépendances |

## 🛠️ Technologies et outils
- Java 21
- Maven
- PostgreSQL 17
- Docker
- JDBC
- Spring Boot, Spring Data JPA, Hibernate
- IntelliJ IDEA

## 📂 Structure du projet

```
java-persistance/
├── 01-jdbc/                 ← SQL écrit à la main
│   ├── sql/                 ← création et remplissage des tables team et player
│   ├── src/main/java/
│   │   ├── data/            ← connexion et DAO : tout le SQL est ici
│   │   ├── model/           ← Player : une ligne de la base devient un objet
│   │   └── Main.java
│   ├── config.properties.example
│   ├── docker-compose.yml   ← base sur le port 5433
│   └── pom.xml
├── 02-jpa/                  ← la même base, avec JPA / Hibernate
│   ├── sql/                 ← les mêmes tables et les mêmes données
│   ├── src/main/java/football/
│   │   ├── data/            ← PlayerRepository : une interface, Spring Data écrit la classe
│   │   ├── model/           ← Player : une entité JPA
│   │   └── FootballJpaApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── docker-compose.yml   ← base sur le port 5434
│   └── pom.xml
└── README.md
```

## 🚀 Lancer un exercice

**Prérequis :** JDK 21 ou plus récent, Docker Desktop.

**Avec IntelliJ IDEA**
1. Cloner le dépôt : `git clone https://github.com/Lucille-R/java-persistance.git`
2. Dans le dossier de l'exercice (ex. `01-jdbc`), démarrer la base : `docker compose up -d`
3. Pour `01-jdbc` uniquement : copier `config.properties.example` en `config.properties` et le remplir avec les valeurs de `docker-compose.yml`.
4. Ouvrir le dossier de l'exercice dans IntelliJ (le projet Maven est détecté automatiquement).
5. Lancer la classe principale : `Main` pour `01-jdbc`, `FootballJpaApplication` pour `02-jpa`.

**En ligne de commande** (depuis le dossier de l'exercice)
```bash
# 01-jdbc (Maven installé)
mvn compile exec:java -Dexec.mainClass=Main

# 02-jpa (Maven Wrapper fourni, Maven non nécessaire)
./mvnw spring-boot:run
```

## 👤 Auteure
**Lucille Richard** · [LinkedIn](https://www.linkedin.com/in/lucille-richard) · Étudiante chez Ada Tech School

## 🎓 Contexte

Projet réalisé dans un cadre pédagogique · Ada Tech School