# QuickLodge

Application de réservation d'hébergement touristique et gestion hôtelière.

## Description

QuickLodge est une application Spring Boot permettant de gérer les réservations d'hébergements touristiques. Elle offre des fonctionnalités complètes pour les voyageurs, les propriétaires d'établissements et les administrateurs.

## Technologies utilisées

- Java 17
- Spring Boot 3.5.10-SNAPSHOT
- Spring Security avec JWT
- Spring Data JPA
- MySQL
- Redis
- Maven
- Lombok
- ModelMapper
- Swagger/OpenAPI

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MySQL 8.0+
- Redis (optionnel)

## Installation

1. Cloner le repository
2. Configurer la base de données MySQL
3. Mettre à jour les paramètres dans `application.yml`
4. Exécuter `mvn clean install`
5. Lancer l'application avec `mvn spring-boot:run`

## Configuration

Les fichiers de configuration se trouvent dans `src/main/resources/`:
- `application.yml` - Configuration principale
- `application-dev.yml` - Configuration développement
- `application-prod.yml` - Configuration production
- `application-test.yml` - Configuration test

## API Documentation

Une fois l'application démarrée, la documentation Swagger est disponible à:
- http://localhost:8080/swagger-ui.html

## Structure du projet

```
src/
├── main/
│   ├── java/com/quicklodge/
│   │   ├── config/          # Configurations Spring
│   │   ├── controller/      # Contrôleurs REST
│   │   ├── service/         # Interfaces de service
│   │   ├── repository/      # Repositories JPA
│   │   ├── entity/          # Entités JPA
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── security/        # Classes de sécurité
│   │   ├── exception/       # Gestion des exceptions
│   │   ├── util/            # Classes utilitaires
│   │   └── mapper/          # Mappers
│   └── resources/
│       ├── application.yml
│       └── db/              # Scripts SQL
└── test/
```

## Licence

Ce projet est sous licence MIT.
