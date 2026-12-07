# Gestion des bénéficiaires et des virements

Projet de preuve de concept (POC) d'une application bancaire permettant aux clients de gérer leurs bénéficiaires et d'effectuer des virements depuis le Web ou un mobile.

L'application repose sur une architecture micro-services mettant en oeuvre les patterns **CQRS** (Command Query Responsibility Segregation) et **Event Sourcing**, avec une intégration d'un assistant conversationnel basé sur l'IA via le protocole MCP.

## Architecture technique

L'architecture suit le pattern API Gateway avec séparation complète des responsabilités d'écriture (commandes) et de lecture (requêtes).

![Architecture technique](screenshots/1.png)

## Diagramme de classes global

Le diagramme présente les deux domaines métier (bénéficiaires et virements) avec leurs agrégats, événements et projections.

![Diagramme de classes](screenshots/2.png)

## Technologies utilisées

**Backend**
- Spring Boot 3.x
- Spring Cloud (Gateway, Eureka, Config)
- Axon Framework (CQRS et Event Sourcing)
- Spring AI (Assistant conversationnel)
- Protocole MCP (Model Context Protocol)

**Frontend**
- React 18
- TypeScript
- Vite
- Axios
- React Router

**Infrastructure**
- Axon Server (Event Store et broker de messages)
- Eureka Server (Découverte de services)
- H2 / PostgreSQL (Bases de données)

## Micro-services

### Services métier

| Service | Port | Description |
|---------|------|-------------|
| beneficiaire-service | 8081 | Gestion des bénéficiaires (CQRS + Event Sourcing) |
| virement-service | 8082 | Gestion des virements avec machine à états |
| chat-bot-service | 8083 | Assistant conversationnel IA via MCP |

### Services techniques

| Service | Port | Description |
|---------|------|-------------|
| discovery-service | 8761 | Eureka Server pour la découverte de services |
| config-service | 9999 | Configuration centralisée (mode native) |
| gateway-service | 8888 | API Gateway (Spring Cloud Gateway) |

## Service de gestion des bénéficiaires

Le service applique les patterns CQRS et Event Sourcing. La partie commande reçoit les demandes de création, et la partie requête expose les données en lecture.

### Connexion à Axon Server

Au démarrage, le service se connecte à Axon Server qui assure le transport des messages et le stockage des événements.

![Connexion Axon Server](screenshots/3.png)

### Création d'un bénéficiaire

Une requête POST sur `/commands/beneficiaires/create` avec un RIB valide retourne le statut 200 et l'identifiant du bénéficiaire créé.

![Création bénéficiaire](screenshots/4.png)

### Validation du RIB

La validité du RIB est vérifiée à la création. Un RIB invalide est rejeté avec un message d'erreur métier.

![Validation RIB](screenshots/5.png)

### Consultation des bénéficiaires

Une requête GET sur `/queries/beneficiaires/all` retourne la liste issue de la base de lecture.

![Liste bénéficiaires](screenshots/6.png)

## Service de gestion des virements

Le service gère les virements selon les patterns CQRS et Event Sourcing avec une machine à états pour les transitions autorisées.

### Connexion à Axon Server

Les deux micro-services métier sont connectés au même serveur Axon.

![Services Axon](screenshots/7.png)

### Création d'un virement

Une requête POST sur `/commands/virements/create` retourne le statut 200 et l'identifiant du virement créé.

![Création virement](screenshots/8.png)

### Rejet d'un bénéficiaire inconnu

Si le bénéficiaire est introuvable, la demande est refusée avec un message d'erreur métier.

![Rejet bénéficiaire inconnu](screenshots/9.png)

### Consultation des virements

Une requête GET sur `/queries/virements/all` retourne les virements enregistrés.

![Liste virements](screenshots/10.png)

## Assistant conversationnel

Le chat-bot-service est un client MCP développé avec Spring AI. Les micro-services métier jouent le rôle de serveurs MCP et lui exposent des outils de lecture.

### Interrogation des bénéficiaires

Le chatbot peut interroger la liste des bénéficiaires via le protocole MCP.

![Chatbot bénéficiaires](screenshots/12.png)

### Interrogation des virements

Le chatbot peut interroger les virements et leur état.

![Chatbot virements](screenshots/13.png)

## Services techniques

### Découverte des services

Eureka Server tient le registre des instances. Les services y sont enregistrés avec le statut UP.

![Eureka Server](screenshots/11.png)

### Configuration centralisée

Le config-service fournit aux micro-services leur configuration commune en mode native.

![Config Service](screenshots/14.png)

![Configuration virement-service](screenshots/15.png)

### Routage par la passerelle API

La gateway-service est le point d'entrée unique et route chaque requête vers le micro-service concerné.

![Consultation via Gateway](screenshots/16.png)

## Interface Web React

L'interface utilisateur a été développée avec React et TypeScript, utilisant Vite comme outil de build. L'application communique avec le backend via la Gateway API.
