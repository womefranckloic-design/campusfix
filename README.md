# CampusFix

Application de signalement et de suivi des incidents sur un campus, réalisée à partir du Business Model Canvas CampusFix.

## Fonctionnalités

- Tableau de bord d’administration avec compteurs par statut.
- Espace usager public pour envoyer un signalement et suivre ceux créés depuis le même appareil.
- Espace d’administration protégé par mot de passe et session.
- Création d’un signalement avec titre, description, catégorie, priorité, nom et emplacement.
- Suivi du cycle Nouveau → En cours → Résolu.
- Recherche, filtres, export du rapport par impression.
- API Spring Boot avec persistance H2 locale.
- Interface React responsive en français.

## Démarrage

Prérequis : Java 17+, Maven et Node.js. Le mot de passe administrateur est fourni au backend par la variable `CAMPUSFIX_ADMIN_PASSWORD`.

Terminal 1 :

```bash
cd ~/campusfix/backend
CAMPUSFIX_ADMIN_PASSWORD='choisir-un-mot-de-passe-long' mvn spring-boot:run
```

Terminal 2 :

```bash
cd ~/campusfix/frontend
npm install
npm run dev
```

Ouvrir http://localhost:5174 pour l’espace étudiant/usager, ou http://localhost:5174/admin pour l’administration. Le backend écoute sur http://localhost:8080. La base locale est conservée dans `backend/data`.

En l’absence du backend, le frontend affiche des données de démonstration. Les changements faits dans ce mode ne sont pas conservés.

## API

- `GET /api/incidents` : liste des incidents.
- `POST /api/incidents` : créer un incident.
- `GET /api/incidents/track/{token}` : suivre un signalement avec son jeton privé.
- `PATCH /api/incidents/{id}/status` : modifier son statut.
- `GET /api/incidents/stats` : compteurs du tableau de bord.
- `POST /api/auth/login` et `POST /api/auth/logout` : ouvrir et fermer la session d’administration.

Le BMC prévoit aussi les notifications, la modération, les rapports mensuels et les espaces multi-établissements. Ce prototype inclut les photos compressées au signalement, le suivi de statut, les compteurs et une démo locale. Les comptes usagers et les notifications restent à ajouter avant un déploiement réel.
