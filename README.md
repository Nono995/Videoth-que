# 🎬 Videotheque API

Une application backend robuste développée avec **Spring Boot 4** et **Java 17** pour la gestion d'un catalogue de films, d'acteurs et de catégories.

## 🚀 Fonctionnalités

- **CRUD Complet** : Gestion des films, acteurs et catégories.
- **Recherche Avancée** : Filtrage par nom/titre via des paramètres de recherche.
- **Gestion des Exceptions** : Système centralisé pour des retours API clairs et structurés.
- **Multi-Profils** : Configuration distincte pour le développement (H2) et la production (PostgreSQL).
- **Initialisation Automatique** : Scripts SQL fournis pour créer le schéma et injecter des données de test.
- **Documentation OpenAPI** : Intégration Swagger pour tester les endpoints facilement.

## 🛠️ Stack Technique

- **Langage** : Java 17
- **Framework** : Spring Boot 4.0.3
- **Persistance** : Spring Data JPA / Hibernate
- **Bases de données** : 
  - **Dev** : H2 (Base de données en mémoire)
  - **Prod** : PostgreSQL
- **Documentation** : Springdoc OpenAPI (Swagger)
- **Outils** : Lombok, Docker, Maven

## 📂 Structure du Projet

- `src/main/java/msi/videotheque/controller` : Points d'entrée de l'API REST.
- `src/main/java/msi/videotheque/service` : Logique métier (interfaces et implémentations).
- `src/main/java/msi/videotheque/model` : Entités JPA.
- `src/main/java/msi/videotheque/repository` : Couche d'accès aux données.
- `src/main/java/msi/videotheque/common` : Gestion globale des exceptions.
- `src/main/resources` : Fichiers de configuration et scripts SQL (`schema.sql`, `data-h2.sql`).

## ⚙️ Installation et Démarrage

### Prérequis
- Java 17 installé.
- Maven installé (ou utiliser le wrapper `./mvnw`).
- Docker (optionnel, pour PostgreSQL).

### Mode Développement (H2)
Par défaut, le profil `dev` est activé. La base H2 est recréée à chaque démarrage.
```bash
./mvnw spring-boot:run
```

### Mode Production (PostgreSQL)
1. Lancez la base de données via Docker :
   ```bash
   docker-compose -f docker/docker-compose.yml up -d
   ```
2. Lancez l'application avec le profil `prod` :
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
   ```

## 📖 Documentation API

Une fois l'application lancée, accédez aux interfaces suivantes :
- **Swagger UI** : [http://localhost:8080/api/swagger-ui/index.html](http://localhost:8080/api/swagger-ui/index.html)
- **JSON OpenAPI** : [http://localhost:8080/api/api-docs](http://localhost:8080/api/api-docs)

*Note : Le context-path est configuré sur `/api`.*

## 🧪 Tests
Une collection Postman est disponible dans le dossier `./postman` pour tester rapidement les endpoints CRUD.

## 🐳 Docker
Le projet inclut une configuration Docker pour simplifier le déploiement de la base de données PostgreSQL dans le dossier `docker/`.
