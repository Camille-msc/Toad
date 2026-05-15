# Toad - API REST RFTG

API REST du projet **RFTG (Raise From The Graveyard)**.

Toad est le backend commun consommé par l'application mobile **Luigi** (Android) et l'interface d'administration **Mario** (Laravel). Elle s'appuie sur la base de données MySQL **Peach**, dérivée du modèle [Sakila](https://dev.mysql.com/doc/sakila/en/) adapté pour la location de DVD.

---

## Le projet RFTG

| Application | Technologie | Description |
|-------------|-------------|-------------|
| **Toad** (ce repo) | Spring Boot (Java) | API REST - backend commun |
| **Luigi** | Android (Java) | Application mobile - réservation de DVD |
| **Mario** | Laravel (Web) | Interface d'administration des réservations |

> Liens des dépôts :
> - Luigi (Mobile Android) : https://github.com/Camille-msc/Luigi.git
> - Mario (Admin Web Laravel) : https://github.com/Camille-msc/Mario.git

---

## Prérequis

- Java 17+
- Maven 3.8+
- MySQL 8+

---

## Installation

### 1. Cloner le dépôt

```bash
git clone <url-du-repo>
cd BTS_SIO_RFTG-2025-2026_BackEnd
```

### 2. Créer la base de données Peach

Exécuter les scripts SQL dans l'ordre depuis le dossier `peach-database/` :

```sql
1_peach-schema.sql          -- création du schéma
2_peach-data.sql            -- données initiales
3_peach-migration-schema_V0.2.sql
4_peach-migration-data_V0.2.sql
5_peach-migration-schema_V0.3.sql
6_peach-migration-schema_V0.4.sql
7_peach-migration-schema_V0.5.sql
8_peach-migration-schema_V0_6.sql
9_peach-migration-schema_V0_7.sql
```

> Créer également un utilisateur MySQL avec les droits sur la base `peach` (les credentials seront renseignés dans `application.properties`).

### 3. Configurer l'application

Copier le fichier exemple et renseigner les valeurs :

```bash
cp toad-backend/src/main/resources/application.properties.example \
   toad-backend/src/main/resources/application.properties
```

Ouvrir `application.properties` et renseigner :
- `spring.datasource.username` - utilisateur MySQL
- `spring.datasource.password` - mot de passe MySQL
- `jwt.secret` - clé secrète pour signer les tokens JWT (chaîne aléatoire)

> `application.properties` est dans le `.gitignore` - il ne sera jamais commité.

### 4. Lancer l'API

```bash
cd toad-backend
mvn spring-boot:run
```

L'API démarre sur le port **8180** : `http://localhost:8180`

---

## Documentation de l'API

- **Spécification OpenAPI** : `toad-backend/Toad.yaml`
- **Collection Postman** : `toad-backend/Toad API.postman_collection.json`

### Principaux endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `POST` | `/customers/verify` | Authentification (retourne le customerId) |
| `GET` | `/films` | Liste de tous les films disponibles |
| `POST` | `/cart/add` | Ajouter un film au panier |
| `DELETE` | `/cart/{rentalId}` | Supprimer un film du panier |
| `DELETE` | `/cart/clear/{customerId}` | Vider tout le panier |
| `POST` | `/cart/checkout` | Valider le panier |

### Authentification

Toutes les requêtes nécessitent un token JWT dans le header :

```
Authorization: Bearer <token>
```

---

## Structure du projet

```
├── peach-database/          # scripts SQL de création et migration de la bdd
└── toad-backend/
    ├── src/main/java/com/rftg/toad/
    │   ├── config/          # jwt, spring security
    │   ├── controller/      # 13 contrôleurs REST
    │   ├── dto/             # objets de transfert (auth, rental...)
    │   ├── model/           # entités JPA (Film, Customer, Rental...)
    │   ├── repository/      # interfaces Spring Data JPA
    │   └── service/         # logique métier
    └── src/main/resources/
        └── application.properties.example
```

---

## Dépendances principales

| Librairie | Usage |
|-----------|-------|
| Spring Boot 3.1.12 | Framework principal |
| Spring Security | Authentification et autorisation |
| Spring Data JPA | Accès base de données |
| JJWT 0.11.5 | Gestion des tokens JWT |
| MySQL Connector 8.0.33 | Pilote JDBC |
| Lombok | Réduction du code boilerplate |