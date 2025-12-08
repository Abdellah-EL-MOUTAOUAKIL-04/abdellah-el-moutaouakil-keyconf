# 🎯 KeyConf - Plateforme de Gestion de Conférences par Microservices

## 📋 Table des Matières

1. [Vue d'ensemble](#vue-densemble)
2. [Architecture des Microservices](#architecture-des-microservices)
3. [Technologies Utilisées](#technologies-utilisées)
4. [Structure du Projet](#structure-du-projet)
5. [Services Détaillés](#services-détaillés)
6. [Configuration et Déploiement](#configuration-et-déploiement)
7. [Sécurité avec Keycloak](#sécurité-avec-keycloak)
8. [Guide d'Installation](#guide-dinstallation)
9. [Concepts des Microservices](#concepts-des-microservices)

## 🎯 Vue d'ensemble

**KeyConf** est une plateforme moderne de gestion de conférences construite sur une architecture de microservices. Elle permet de gérer des conférences, des présentations (keynotes), des évaluations et offre une interface utilisateur complète avec authentification sécurisée.

### Objectifs du Projet

- Démontrer les concepts des microservices
- Implémenter les patterns essentiels (Service Discovery, Configuration centralisée, API Gateway)
- Intégrer la sécurité avec Keycloak
- Fournir une interface utilisateur moderne avec Angular

## 🏗️ Architecture des Microservices

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   Keycloak      │    │   MySQL         │
│   (Angular)     │    │   (Auth Server) │    │   (Database)    │
│   Port: 4200    │    │   Port: 8091    │    │   Port: 3306    │
└─────────┬───────┘    └─────────┬───────┘    └─────────┬───────┘
          │                      │                      │
          │                      │                      │
          ▼                      ▼                      ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│  Gateway        │    │  Config         │    │  Discovery      │
│  Service        │◄──►│  Service        │◄──►│  Service        │
│  Port: 8080     │    │  Port: 8889     │    │  (Eureka)       │
└─────────┬───────┘    └─────────────────┘    │  Port: 8761     │
          │                                   └─────────────────┘
          │
    ┌─────▼─────┐
    │           │
    ▼           ▼
┌─────────────────┐    ┌─────────────────┐
│  Conference     │◄──►│  Keynote        │
│  Service        │    │  Service        │
│  Port: 8083     │    │  Port: 8082     │
│  (H2 Database)  │    │  (H2 Database)  │
└─────────────────┘    └─────────────────┘
```

## 🛠️ Technologies Utilisées

### Backend

- **Spring Boot 3.5.7** - Framework principal
- **Spring Cloud 2025.0.0** - Écosystème microservices
- **Java 17** - Version du langage
- **Maven** - Gestionnaire de dépendances

### Microservices Stack

- **Netflix Eureka** - Service Discovery
- **Spring Cloud Config** - Configuration centralisée
- **Spring Cloud Gateway** - API Gateway
- **OpenFeign** - Communication inter-services
- **Resilience4j** - Circuit Breaker pattern

### Base de Données

- **H2 Database** - Base de données en mémoire pour les services
- **MySQL 8.0** - Base de données pour Keycloak
- **Spring Data JPA** - ORM et accès aux données

### Sécurité

- **Keycloak 24.0.1** - Serveur d'authentification et d'autorisation
- **OAuth 2.0 / OpenID Connect** - Standards de sécurité

### Frontend

- **Angular 19.2** - Framework frontend
- **Angular Material** - Composants UI
- **Keycloak Angular** - Intégration SSO

### DevOps

- **Docker Compose** - Orchestration des conteneurs
- **Swagger/OpenAPI 3** - Documentation API

## 📁 Structure du Projet

```
keyconf-microservices/
├── 🔧 compose.yml                    # Orchestration Docker
├── 🔧 keyconf-microservices.iml      # Configuration IntelliJ
│
├── 📡 config-service/               # Service de configuration
│   ├── src/main/java/.../ConfigServiceApplication.java
│   └── pom.xml
│
├── 🔍 discovery-service/            # Service de découverte (Eureka)
│   ├── src/main/java/.../DiscoveryServiceApplication.java
│   └── pom.xml
│
├── 🌐 gateway-service/              # Passerelle API
│   ├── src/main/java/.../GatewayServiceApplication.java
│   └── pom.xml
│
├── 📋 conference-service/           # Service des conférences
│   ├── src/main/java/.../
│   │   ├── ConferenceServiceApplication.java
│   │   ├── entities/               # Entités JPA
│   │   ├── repository/             # Repositories
│   │   ├── service/               # Logique métier
│   │   ├── web/                   # Contrôleurs REST
│   │   ├── feign/                 # Clients Feign
│   │   └── config/                # Configuration
│   └── pom.xml
│
├── 🎤 keynote-service/             # Service des présentations
│   ├── src/main/java/.../KeynoteServiceApplication.java
│   └── pom.xml
│
├── 🖥️ frontend/                    # Application Angular
│   ├── src/app/
│   │   ├── components/            # Composants Angular
│   │   ├── services/              # Services Angular
│   │   ├── guards/                # Guards d'authentification
│   │   └── interceptors/          # Intercepteurs HTTP
│   ├── package.json
│   └── angular.json
│
├── ⚙️ keyconf-config/              # Fichiers de configuration
│   ├── application.properties      # Configuration globale
│   ├── conference-service-dev.properties
│   └── keynote-service-dev.properties
│
├── 🐳 docker/                      # Configuration Docker
│   └── keycloak/realms/           # Configuration des royaumes Keycloak
│
└── 💾 volume-data/                 # Données persistantes
    └── mysql_keycloak_data/       # Données MySQL pour Keycloak
```

## 🔧 Services Détaillés

### 1. 🔍 Discovery Service (Port: 8761)

**Responsabilité**: Registre des services (Netflix Eureka Server)

**Fonctionnalités**:

- Enregistrement automatique des services
- Découverte des services
- Surveillance de la santé des services
- Interface web de monitoring

**Annotations clés**:

```java
@SpringBootApplication
@EnableEurekaServer
```

### 2. 📡 Config Service (Port: 8889)

**Responsabilité**: Configuration centralisée

**Fonctionnalités**:

- Centralisation des configurations
- Configuration par environnement
- Rechargement dynamique des configurations
- Intégration avec Git (optionnel)

**Annotations clés**:

```java
@SpringBootApplication
@EnableConfigServer
```

### 3. 🌐 Gateway Service (Port: 8080)

**Responsabilité**: Point d'entrée unique (API Gateway)

**Fonctionnalités**:

- Routage intelligent des requêtes
- Load balancing
- Filtrage et transformation des requêtes
- Sécurisation centralisée
- CORS handling

### 4. 📋 Conference Service (Port: 8083)

**Responsabilité**: Gestion des conférences

**Entités principales**:

- `Conference`: Informations sur les conférences
- `Review`: Évaluations des conférences
- `ConferenceType`: Types de conférences (ACADEMIC, COMMERCIAL, etc.)

**Fonctionnalités**:

- CRUD des conférences
- Système d'évaluation
- Communication avec Keynote Service via Feign
- Base de données H2 intégrée

**Endpoints principaux**:

```
GET    /api/conferences              # Liste des conférences
POST   /api/conferences              # Créer une conférence
GET    /api/conferences/{id}         # Détails d'une conférence
PUT    /api/conferences/{id}         # Modifier une conférence
DELETE /api/conferences/{id}         # Supprimer une conférence
GET    /api/conferences/{id}/reviews # Évaluations d'une conférence
```

### 5. 🎤 Keynote Service (Port: 8082)

**Responsabilité**: Gestion des présentations principales

**Fonctionnalités**:

- CRUD des keynotes
- Association avec les conférences
- Gestion des intervenants
- Base de données H2 intégrée

### 6. 🖥️ Frontend Service (Port: 4200)

**Responsabilité**: Interface utilisateur

**Fonctionnalités**:

- Interface responsive avec Angular Material
- Authentification SSO avec Keycloak
- Gestion des conférences et keynotes
- Tableaux de bord interactifs

**Structure Angular**:

- **Components**: Composants réutilisables
- **Services**: Communication avec les APIs
- **Guards**: Protection des routes
- **Interceptors**: Ajout automatique des tokens d'authentification

## ⚙️ Configuration et Déploiement

### Configuration Centralisée

Les configurations sont centralisées dans le dossier `keyconf-config/`:

```properties
# application.properties (configuration globale)
global.params.x1=global1
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
springdoc.swagger-ui.path=/swagger-ui.html
spring.h2.console.enabled=true
```

### Variables d'Environnement Docker

```yaml
# compose.yml
services:
  keycloak:
    environment:
      KEYCLOAK_ADMIN: admin
      KEYCLOAK_ADMIN_PASSWORD: admin
      DB_VENDOR: MYSQL
      DB_ADDR: mysql
      DB_DATABASE: keycloak
```

## 🔒 Sécurité avec Keycloak

### Architecture de Sécurité

```
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│   Client    │───►│  Keycloak   │◄──►│   MySQL     │
│  (Angular)  │    │   Server    │    │  Database   │
└─────────────┘    └─────────────┘    └─────────────┘
       │                   │
       │ 1. Login Request  │
       │◄─────────────────►│
       │ 2. JWT Token      │
       │                   │
       ▼                   │
┌─────────────┐           │
│   Gateway   │           │
│   Service   │           │
└─────┬───────┘           │
      │ 3. Validate Token │
      │◄─────────────────►│
      ▼
┌─────────────┐
│ Microservice│
│  (Business) │
└─────────────┘
```

### Configuration Keycloak

1. **Realm**: Espace de noms pour les utilisateurs et applications
2. **Client**: Applications qui peuvent demander l'authentification
3. **Users**: Utilisateurs du système
4. **Roles**: Rôles et permissions

**Accès Admin Keycloak**:

- URL: http://localhost:8091
- Username: `admin`
- Password: `admin`

### Intégration Frontend

```typescript
// Keycloak configuration
const keycloakConfig: KeycloakConfig = {
  url: "http://localhost:8091",
  realm: "keyconf-realm",
  clientId: "keyconf-client",
};
```

## 🚀 Guide d'Installation

### Prérequis

- Java 17+
- Node.js 18+
- Docker & Docker Compose
- Maven 3.6+

### Installation Étape par Étape

#### 1. Cloner le Projet

```bash
git clone <repository-url>
cd keyconf-microservices
```

#### 2. Démarrer l'Infrastructure (Keycloak + MySQL)

```bash
# Démarrer les services d'infrastructure
docker-compose up -d keycloak-db keycloak

# Vérifier que Keycloak est accessible
curl http://localhost:8091
```

#### 3. Démarrer les Microservices Backend

```bash
# Terminal 1 - Discovery Service
cd discovery-service
mvn spring-boot:run

# Terminal 2 - Config Service
cd config-service
mvn spring-boot:run

# Terminal 3 - Gateway Service (attendre que Discovery soit prêt)
cd gateway-service
mvn spring-boot:run

# Terminal 4 - Conference Service
cd conference-service
mvn spring-boot:run

# Terminal 5 - Keynote Service
cd keynote-service
mvn spring-boot:run
```

#### 4. Démarrer le Frontend

```bash
cd frontend
npm install
npm start
```

### Ordre de Démarrage Recommandé

1. **Keycloak** (Infrastructure)
2. **Discovery Service** (Eureka Registry)
3. **Config Service** (Configuration centralisée)
4. **Gateway Service** (Point d'entrée)
5. **Business Services** (Conference, Keynote)
6. **Frontend** (Interface utilisateur)

### Vérification du Déploiement

- Eureka Dashboard: http://localhost:8761
- Config Server: http://localhost:8889
- Gateway: http://localhost:8080
- Conference API: http://localhost:8080/api/conferences
- Keycloak Admin: http://localhost:8091
- Frontend: http://localhost:4200

## 📚 Concepts des Microservices

### 1. Service Discovery Pattern

**Problème**: Comment les services se trouvent-ils mutuellement dans un environnement distribué?

**Solution**: Netflix Eureka

- **Service Registry**: Base de données centralisée des services
- **Service Registration**: Auto-enregistrement des services
- **Service Discovery**: Résolution dynamique des adresses

```java
// Configuration Eureka Client
@EnableEurekaClient
public class ConferenceServiceApplication {
    // Le service s'enregistre automatiquement
}
```

### 2. Configuration Externalisée

**Problème**: Comment gérer les configurations dans un environnement distribué?

**Solution**: Spring Cloud Config

- Configuration centralisée dans des fichiers externes
- Rechargement dynamique sans redémarrage
- Configurations par environnement (dev, test, prod)

### 3. API Gateway Pattern

**Problème**: Comment exposer les microservices aux clients externes?

**Solution**: Spring Cloud Gateway

- Point d'entrée unique
- Routage intelligent
- Cross-cutting concerns (sécurité, logging, rate limiting)

```yaml
# Routes configuration
spring:
  cloud:
    gateway:
      routes:
        - id: conference-service
          uri: lb://CONFERENCE-SERVICE
          predicates:
            - Path=/api/conferences/**
```

### 4. Circuit Breaker Pattern

**Problème**: Comment gérer les pannes en cascade?

**Solution**: Resilience4j

- Isolation des défaillances
- Fallback mechanisms
- Monitoring de la santé des services

### 5. Inter-Service Communication

**Options**:

- **Synchrone**: OpenFeign (REST)
- **Asynchrone**: Message Queues (RabbitMQ, Kafka)

```java
// Communication Feign
@FeignClient(name = "KEYNOTE-SERVICE")
public interface KeynoteRestClient {
    @GetMapping("/api/keynotes/conference/{id}")
    List<Keynote> getKeynotesByConferenceId(@PathVariable Long id);
}
```

### 6. Patterns de Données

- **Database per Service**: Chaque service a sa propre base
- **Saga Pattern**: Transactions distribuées
- **CQRS**: Séparation Command/Query

### 7. Observabilité

- **Distributed Tracing**: Suivi des requêtes cross-services
- **Metrics**: Métriques business et techniques
- **Centralized Logging**: Logs agrégés

## 🔄 Flux de Données Typiques

### Flux d'Authentification

1. Utilisateur → Frontend (Login)
2. Frontend → Keycloak (Credentials)
3. Keycloak → Frontend (JWT Token)
4. Frontend → Gateway (Request + Token)
5. Gateway → Keycloak (Token Validation)
6. Gateway → Microservice (Authorized Request)

### Flux Business: Créer une Conférence

1. Frontend → Gateway (`POST /api/conferences`)
2. Gateway → Conference Service (Route Request)
3. Conference Service → Database (Persist Conference)
4. Conference Service → Keynote Service (Feign Call - Get Related Keynotes)
5. Response remonte la chaîne

## 🧪 Tests et Qualité

### Types de Tests

- **Unit Tests**: Tests unitaires par service
- **Integration Tests**: Tests d'intégration avec base de données
- **Contract Tests**: Tests des contrats entre services
- **End-to-End Tests**: Tests complets du parcours utilisateur

### Documentation API

- **Swagger UI**: Documentation interactive des APIs
- **OpenAPI 3**: Spécification standard des APIs REST

**Accès Swagger**:

- Conference Service: http://localhost:8083/swagger-ui.html
- Keynote Service: http://localhost:8082/swagger-ui.html

## 🔍 Monitoring et Observabilité

### Actuator Endpoints

Chaque service expose des endpoints de monitoring :

```
GET /actuator/health    # État de santé
GET /actuator/info      # Informations du service
GET /actuator/metrics   # Métriques
GET /actuator/env       # Variables d'environnement
```

### Eureka Dashboard

Interface web pour visualiser :

- Services enregistrés
- État des instances
- Métadonnées des services

## 🛠️ Dépannage

### Problèmes Courants

1. **Service non trouvé dans Eureka**

   - Vérifier que Discovery Service est démarré
   - Contrôler la configuration Eureka dans application.properties

2. **Configuration non chargée**

   - Vérifier que Config Service est accessible
   - Contrôler les noms des fichiers de configuration

3. **Erreurs d'authentification**

   - Vérifier que Keycloak est démarré et accessible
   - Contrôler la configuration du realm et du client

4. **Communication inter-services échoue**
   - Vérifier l'enregistrement des services dans Eureka
   - Contrôler les configurations Feign

### Logs Utiles

```bash
# Logs des services
docker-compose logs keycloak
docker-compose logs keycloak-db

# Vérifier l'état d'Eureka
curl http://localhost:8761/eureka/apps

# Tester les endpoints
curl http://localhost:8080/api/conferences
curl http://localhost:8082/api/keynotes
```

## 🚀 Améliorations Futures

### Fonctionnalités

- [ ] Système de notifications en temps réel
- [ ] Cache distribué (Redis)
- [ ] Message Queues (RabbitMQ/Kafka)
- [ ] Monitoring avancé (Prometheus + Grafana)
- [ ] CI/CD Pipeline
- [ ] Kubernetes Deployment

### Patterns Avancés

- [ ] Saga Pattern pour les transactions distribuées
- [ ] CQRS et Event Sourcing
- [ ] Rate Limiting
- [ ] Blue-Green Deployment

## 📖 Ressources Additionnelles

### Documentation Officielle

- [Spring Cloud](https://spring.io/projects/spring-cloud)
- [Netflix Eureka](https://github.com/Netflix/eureka)
- [Keycloak Documentation](https://www.keycloak.org/documentation)
- [Angular Documentation](https://angular.io/docs)

### Patterns et Bonnes Pratiques

- [Microservices Patterns - Chris Richardson](https://microservices.io/patterns/)
- [12 Factor App](https://12factor.net/)
- [Building Microservices - Sam Newman](https://www.oreilly.com/library/view/building-microservices/9781491950340/)

---

## 👥 Équipe de Développement

**Auteur**: Abdellah EL MOUTAOUAKIL

---

_Ce projet est un exemple éducatif démontrant les concepts fondamentaux des microservices avec Spring Cloud._
