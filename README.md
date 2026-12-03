# 🗄️ Java Persistance

Exercices Java sur la persistance des données : SQL écrit à la main avec JDBC, puis ORM avec JPA / Hibernate, puis données reliées et testées.

## 📝 Description
*Exercices réalisés dans le cadre de la formation Concepteur Développeur d'Applications à Ada Tech School (spécialisation full-stack).*

Ce dépôt suit mon apprentissage de la persistance en Java. Chaque étape est un projet Maven indépendant, rangé dans son propre dossier, et fait pratiquer une notion précise.

## 📚 Exercices

| Thème | Exercice | Notions pratiquées |
|-------|----------|--------------------|
| JDBC | Football : des clubs et leurs joueurs, interrogés en SQL écrit à la main | Base PostgreSQL dans Docker, DAO, `PreparedStatement`, `ResultSet`, try-with-resources, `SQLException` |


## 🛠️ Technologies et outils
- Java 21
- Maven
- PostgreSQL 17
- Docker
- JDBC
- IntelliJ IDEA

## 📂 Structure du projet

```
java-persistance/
├── 01-jdbc/
│   ├── sql/                 ← création et remplissage des tables team et player
│   ├── src/main/java/
│   │   ├── data/            ← connexion et DAO : tout le SQL est ici
│   │   ├── model/           ← Player : une ligne de la base devient un objet
│   │   └── Main.java
│   ├── config.properties.example
│   ├── docker-compose.yml
│   └── pom.xml
└── README.md
```

## 🚀 Lancer un exercice

**Prérequis :** JDK 21 ou plus récent, Docker Desktop.

**Avec IntelliJ IDEA**
1. Cloner le dépôt : `git clone https://github.com/Lucille-R/java-persistance.git`
2. Dans le dossier de l'exercice (ex. `01-jdbc`), démarrer la base : `docker compose up -d`
3. Copier `config.properties.example` en `config.properties` et le remplir avec les valeurs de `docker-compose.yml`.
4. Ouvrir le dossier de l'exercice dans IntelliJ (le projet Maven est détecté automatiquement).
5. Lancer la méthode `main` de `Main`.

**En ligne de commande** (Maven installé, depuis le dossier de l'exercice)
```bash
mvn compile exec:java -Dexec.mainClass=Main
```

## 👤 Auteure
**Lucille Richard** · [LinkedIn](https://www.linkedin.com/in/lucille-richard) · Étudiante chez Ada Tech School

## 🎓 Contexte

Projet réalisé dans un cadre pédagogique · Ada Tech School