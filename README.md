# Référentiel des essais LPEE

Application web de gestion du référentiel des essais de laboratoire, développée dans le cadre d'un Projet de Fin d'Année (PFA). Elle permet de centraliser les informations relatives aux essais, aux ressources associées et aux différentes unités du laboratoire.

Le projet repose sur une architecture **Frontend / Backend**, composée d'une interface web React et d'une API REST développée avec Spring Boot.

## Présentation du projet

L'application a pour objectif de faciliter la gestion et la consultation du référentiel des essais de laboratoire. Elle centralise les données relatives aux essais, produits, équipements, normes, organismes, unités et utilisateurs.

Elle propose également un espace sécurisé avec authentification et un tableau de bord dont le contenu s'adapte au rôle et à l'unité de l'utilisateur connecté.

## Fonctionnalités principales

- **Authentification et sécurité :** connexion par matricule et mot de passe, gestion des sessions JWT et vérification de leur expiration.
- **Gestion des utilisateurs :** consultation et modification du profil, changement de mot de passe et gestion des comptes.
- **Tableau de bord :** affichage d'indicateurs et de statistiques adaptés au rôle de l'utilisateur.
- **Gestion du référentiel :** gestion des essais, produits, familles de produits, équipements, marques, normes, organismes, unités et régions.
- **Vue 360 des essais :** consultation des informations détaillées des essais et de leurs affectations aux unités.
- **Historique des opérations :** suivi des créations, modifications et suppressions effectuées dans l'application.
- **Gestion documentaire :** gestion des documents associés aux essais.
- **Gestion des réalisations :** suivi des réalisations d'essais et de leurs paramètres.
- **Gestion des associations :** association des essais aux équipements et gestion de leur conformité aux normes.
- **Gestion des normes :** consultation des publications de normes et de leurs organismes associés.
- **Gestion des images :** téléversement et consultation des images des organismes.

## Technologies utilisées

| Domaine | Technologies |
|---|---|
| Frontend | React 19, React Router 7, Vite 8, Axios |
| Interface utilisateur | Lucide React, SweetAlert2 |
| Backend | Java 21, Spring Boot 4.1 |
| API et persistance | Spring MVC, Spring Data JPA, Hibernate |
| Sécurité | Spring Security, JWT (JJWT), BCrypt |
| Base de données | PostgreSQL |
| Outils complémentaires | MapStruct, Lombok, AspectJ |

## Architecture du projet

Le projet est organisé en deux applications indépendantes qui communiquent via une API REST :

```text
referentiel-essais-lpee/
│
├── lpee-frontend/
│   └── Application React (Vite)
│       ├── src/
│       │   ├── pages/
│       │   ├── services/
│       │   └── ...
│       ├── public/
│       ├── package.json
│       └── vite.config.js
│
└── lpee-backend/
    └── API REST Spring Boot
        ├── src/
        │   ├── main/
        │   │   ├── java/
        │   │   └── resources/
        │   └── test/
        ├── pom.xml
        └── mvnw
```

### Communication entre les composants

1. L'utilisateur interagit avec l'interface React.
2. Le frontend envoie des requêtes HTTP à l'API REST à l'aide d'Axios.
3. Le backend Spring Boot traite les requêtes à travers ses contrôleurs et services.
4. Les données sont consultées ou enregistrées dans PostgreSQL via Spring Data JPA.
5. Les réponses sont retournées au frontend au format JSON.

L'authentification repose sur des jetons JWT transmis dans l'en-tête `Authorization` des requêtes protégées.

## Auteur

**Zakaria RITI**

Projet de Fin d'Année (PFA) — Génie Informatique

Institut Supérieur du Génie Appliqué (IGA)
