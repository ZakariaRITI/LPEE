# Référentiel des essais LPEE

Application web de gestion du référentiel des essais de laboratoire, de leurs ressources associées et des unités concernées. Le dépôt contient une interface React, une API REST Spring Boot et une sauvegarde PostgreSQL.

## Présentation

Le projet centralise les définitions d’essais et les données qui leur sont liées : produits, équipements, normes, unités, utilisateurs et réalisations. Il propose un espace authentifié avec un tableau de bord adapté au rôle et à l’unité de l’utilisateur.

## Fonctionnalités

- Connexion par matricule et mot de passe, avec session JWT et vérification de son expiration.
- Consultation et modification du profil, y compris le changement de mot de passe.
- Tableau de bord avec indicateurs et répartitions selon le rôle de l’utilisateur.
- Gestion des essais, produits, familles de produits, équipements, marques, normes, organismes, unités, régions et utilisateurs.
- Vue 360 des essais et de leurs affectations aux unités.
- Historique des créations, modifications et suppressions effectuées par les services.
- Téléversement et consultation des images d’organismes ; les requêtes multipart sont limitées à 5 Mo.
- Pagination et filtrage des listes d’unités et de régions.
- API pour les documents, les réalisations d’essais, les paramètres, les associations essais-équipements, les conformités aux normes et les publications de normes.

Un composant frontend `RealisationEssai` est présent et utilise l’API, mais il n’est actuellement relié ni au menu ni au rendu du tableau de bord. Il ne doit donc pas être présenté comme un écran accessible depuis la navigation.

## Technologies utilisées

| Domaine | Technologies |
| --- | --- |
| Frontend | React 19, React Router 7, Vite 8, Axios, Lucide React, SweetAlert2 |
| Backend | Java 21, Spring Boot 4.1, Spring MVC, Spring Data JPA, Spring Security, Bean Validation |
| Base de données | PostgreSQL, Hibernate |
| Mapping et outils | MapStruct, Lombok, AspectJ |
| Authentification | JWT avec JJWT, mots de passe hachés avec BCrypt |

Les versions sont issues des fichiers de configuration du dépôt. La version de Node.js et celle du Maven Wrapper ne sont pas définies dans le projet.

## Architecture

```text
Navigateur
└── Application React (Vite, port 5173)
    └── Axios : requêtes JSON avec Authorization: Bearer <JWT>
        └── API REST Spring Boot (port 8080)
            ├── Contrôleurs
            ├── Services
            ├── Repositories et entités JPA
            ├── PostgreSQL (lpee_db)
            └── Stockage local des images d’organismes
