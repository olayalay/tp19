# TP19 - Architecture Microservices avec Spring Cloud

## 📋 Description du Projet

Ce projet est une implémentation complète d'une architecture microservices en utilisant **Spring Boot**, **Spring Cloud**, et **Eureka** comme registry de services. L'application gère une gestion de clients et de véhicules (voitures) avec communication inter-services via **Feign Client**.

## 🏗️ Architecture du Projet

Le projet est composé de 4 modules principaux :

### 1. **Eureka Server** 
- Service de découverte et d'enregistrement de services
- Port : `8761`
- Tous les autres microservices s'enregistrent automatiquement

### 2. **Gateway (API Gateway)**
- Routeur central pour tous les appels API
- Port : `8080`
- Routes vers les services :
  - `/clients/**` → Service Client
  - `/voitures/**` → Service Voiture
- Découverte dynamique des services via Eureka

### 3. **Service Client**
- Gère les clients de l'application
- Port : `8081`
- Base de données H2 intégrée
- Endpoints :
  - `GET /clients` - Récupérer tous les clients
  - `GET /clients/{id}` - Récupérer un client par ID
  - `POST /clients` - Créer un nouveau client
  - `PUT /clients/{id}` - Mettre à jour un client
  - `DELETE /clients/{id}` - Supprimer un client

### 4. **Service Voiture**
- Gère les véhicules et leur association avec les clients
- Port : `8082`
- Communication avec Service Client via Feign Client
- Base de données H2 intégrée
- Endpoints :
  - `GET /voitures` - Récupérer tous les véhicules
  - `GET /voitures/{id}` - Récupérer un véhicule par ID
  - `GET /voitures/client/{id}` - Récupérer les véhicules d'un client
  - `POST /voitures` - Créer un nouveau véhicule
  - `PUT /voitures/{id}` - Mettre à jour un véhicule
  - `DELETE /voitures/{id}` - Supprimer un véhicule

## 🚀 Démarrage du Projet

### Prérequis
- **Java 11+** ou **Java 17+**
- **Maven 3.6+**
- **Git**

### Installation et Démarrage

#### 1. Démarrer Eureka Server
```bash
cd Eureka-Server
mvn spring-boot:run
```
Accédez à : http://localhost:8761

#### 2. Démarrer le Service Client
```bash
cd Client
mvn spring-boot:run
```

#### 3. Démarrer le Service Voiture
```bash
cd Voiture
mvn spring-boot:run
```

#### 4. Démarrer la Gateway
```bash
cd GateWay
mvn spring-boot:run
```

### Accès à l'Application
- **Gateway** : http://localhost:8080
- **Eureka Console** : http://localhost:8761/eureka/web
- **Service Client** : http://localhost:8081
- **Service Voiture** : http://localhost:8082

## 📊 Structure des Données

### Entité Client
```json
{
  "id": 1,
  "nom": "Rabab SELIMANI",
  "age": 23.0
}
```

### Entité Voiture
```json
{
  "id": 1,
  "marque": "Toyota",
  "immatriculation": "A 25 333",
  "modele": "Corolla",
  "idClient": 1,
  "client": {
    "id": 1,
    "nom": "Rabab SELIMANI",
    "age": 23.0
  }
}
```

## 🔧 Configuration

### Base de Données H2
- Type : Base de données en mémoire
- Console d'accès : http://localhost:{port}/h2-console
- Les fichiers de configuration se trouvent dans `src/main/resources/application.properties`

### Propriétés de Configuration

Chaque service possède un fichier `application.properties` avec :
- `spring.application.name` - Nom du service
- `server.port` - Port d'exécution
- `eureka.client.service-url.defaultZone` - URL du serveur Eureka

## 📝 Commentaires du Code

Tous les commentaires du code ont été traduits en français pour faciliter la compréhension :
- **VoitureApplication.java** : Commentaires sur l'initialisation de la base de données
- **VoitureController.java** : Commentaires sur le remplissage des données clients
- Tous les autres fichiers : Documentation en français

## 🔄 Communication Inter-Services

Le Service Voiture communique avec le Service Client via :
- **Feign Client** pour les appels REST
- **Service Discovery** (Eureka) pour localiser le Service Client
- Interface `ClientService` pour l'abstraction

## ✨ Fonctionnalités Principales

1. **Discovery et Registration** : Enregistrement automatique des services
2. **API Gateway** : Routage centralisé des requêtes
3. **Communication Inter-Services** : Via Feign Client avec loadbalancing
4. **Persistance des Données** : Avec Spring Data JPA et H2
5. **REST APIs** : Endpoints complets avec gestion d'erreurs

## 🛠️ Améliorations Possibles

- Ajouter la sécurité (Spring Security, OAuth2)
- Implémenter un système de logging centralisé (ELK Stack)
- Ajouter un circuit breaker (Hystrix/Resilience4j)
- Configurer le monitoring (Spring Boot Actuator, Prometheus)
- Ajouter des tests unitaires et d'intégration
- Conteneuriser l'application (Docker)
- Orchestrer avec Kubernetes

## 📚 Ressources Utiles

- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Eureka Wiki](https://github.com/Netflix/eureka/wiki)
- [Spring Cloud Gateway](https://spring.io/projects/spring-cloud-gateway)

## 👥 Auteur

Projet réalisé dans le cadre d'un travail pratique sur les architectures microservices.

## 📄 Licence

Ce projet est fourni à titre éducatif.
