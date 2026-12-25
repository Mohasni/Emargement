# Émargement

> Application web d'émargement numérique pour centres de formation : planning, signature des présences, absences, justificatifs et exports.

![Planning des créneaux](captures/planning.png)

**English summary.** Émargement is a full-stack attendance platform for training centres: scheduling, digital sign-in, absences, supporting documents and exports. It was built by a team with Java 17 / Spring Boot 4, React 19, PostgreSQL and Keycloak. This repository is a showcase: design documents, architecture, selected code excerpts and my contribution. The full source code is private.

> **Dépôt vitrine.** Émargement est un projet d'équipe et son code complet est privé. Ce dépôt présente l'application, sa conception, la partie que j'ai réalisée et quelques extraits de code.

| À lire | Contenu |
|---|---|
| [**Conception**](docs/conception.md) | Besoin, personas, cas d'utilisation, règles métier, user stories, maquettes, modèle de données |
| [**Architecture**](docs/architecture.md) | Organisation du code, tâches automatiques, exports |
| [**Extraits de code**](extraits/README.md) | Six extraits commentés, en Java et en React |

---

## En bref

| | |
|---|---|
| **Le besoin** | Remplacer les feuilles de présence papier et le suivi manuel des absences |
| **Utilisateurs** | Administrateur, formateur, stagiaire |
| **Cadre** | Projet en équipe, réalisé en alternance chez Novadvis, pendant ma formation de Concepteur Développeur d'Applications (2026) |
| **Mon rôle** | Développeur full-stack : près de la moitié du code, côté API et côté interface |

## Ce que fait l'application

- **Administrateur** : gère les comptes, les formations, les sessions et le planning, suit les présences et produit les exports.
- **Formateur** : consulte son planning, suit la feuille de présence de ses cours et traite les justificatifs.
- **Stagiaire** : consulte son planning, signe sa présence en ligne et justifie ses absences.

![Catalogue des formations](captures/formations.png)

```mermaid
flowchart LR
    A["Session<br/>un groupe, une formation"] --> B["Créneau<br/>un cours au planning"]
    B --> C{"Présence<br/>signée ?"}
    C -->|oui| D["Présent ou en retard"]
    C -->|non| E["Absence"]
    E --> F["Justificatif<br/>déposé puis vérifié"]
    D --> G["Exports"]
    F --> G
```

## La conception

Avant de coder, nous avons écrit les personas, les règles métier et les user stories, puis dessiné les écrans et le modèle de données.

| Maquette | Écran réalisé |
|---|---|
| ![Maquette de la feuille d'émargement](docs/maquettes/feuille-emargement.png) | ![Feuille de présence réalisée](captures/feuille-presence.png) |

```mermaid
erDiagram
    FORMATION ||--o{ MODULE : "est découpée en"
    FORMATION ||--o{ SESSION : "est donnée en"
    SESSION ||--o{ CRENEAU : "est planifiée en"
    SESSION ||--o{ INSCRIPTION : "accueille"
    UTILISATEUR ||--o{ INSCRIPTION : "s'inscrit par"
    CRENEAU ||--o{ EMARGEMENT : "attend"
    UTILISATEUR ||--o{ EMARGEMENT : "signe"
    EMARGEMENT ||--o| ABSENCE : "peut devenir"
    ABSENCE ||--o| JUSTIFICATIF : "est expliquée par"
```

Tout est détaillé dans la page [Conception](docs/conception.md).

## Ma partie

J'ai travaillé sur toute la chaîne, de la base de données à l'écran, principalement sur ces modules.

### Planning et créneaux

Calendrier par semaine ou par mois, et création d'un cours isolé ou d'une série de cours jusqu'à une date de fin.

| Création d'un cours | Planning vu par le stagiaire |
|---|---|
| ![Création d'un créneau](captures/creation-creneau.png) | ![Planning du stagiaire](captures/planning-stagiaire.png) |

Code : [planningEnSerie.js](extraits/front-end/planningEnSerie.js) et [CalendrierCreneaux.jsx](extraits/front-end/CalendrierCreneaux.jsx).

### Absences et justificatifs

Suivi des absences, dépôt d'un justificatif par le stagiaire, puis validation ou refus, avec un écran adapté à chaque rôle.

| Côté stagiaire | Côté administrateur |
|---|---|
| ![Suivi des absences d'un stagiaire](captures/mes-absences.png) | ![Gestion des absences](captures/gestion-absences.png) |

Code : [AbsencesAutomatiques.java](extraits/back-end/AbsencesAutomatiques.java).

### Sessions et modules de formation

Une grande partie de la gestion des sessions, et le découpage des formations en modules, avec leur avancement.

![Liste des sessions](captures/sessions.png)

| Détail d'une session | Modules d'une formation |
|---|---|
| ![Détail d'une session](captures/detail-session.png) | ![Modules d'une formation](captures/modules.png) |

Code : [ModuleDates.java](extraits/back-end/ModuleDates.java).

### Écrans d'émargement

La majeure partie des écrans de présence, conçus avec l'équipe : feuille du formateur et espace du stagiaire.

| Feuille de présence du formateur | Espace du stagiaire |
|---|---|
| ![Feuille de présence](captures/feuille-presence.png) | ![Espace du stagiaire](captures/espace-stagiaire.png) |

### Exports et affichage mobile

Exports des présences en PDF, en Excel et en CSV pour les organismes financeurs, et adaptation de l'interface aux petits écrans.

Code : [ExportPdf.java](extraits/back-end/ExportPdf.java).

*Les personnes et les données affichées sont fictives.*

## Le travail de l'équipe

Mes coéquipiers ont notamment pris en charge la gestion des utilisateurs, les notifications, les tests unitaires et la conteneurisation. Nous avons travaillé avec Git, une branche par fonctionnalité et des pull requests.

## Stack technique

| Rôle | Technologies |
|---|---|
| **Back-end** | Java 17, Spring Boot 4, Spring Security, Spring Data JPA, MapStruct |
| **Front-end** | React 19, Tailwind CSS 4, FullCalendar, Vite |
| **Données** | PostgreSQL |
| **Authentification** | Keycloak, avec un accès par rôle |
| **Documents** | Thymeleaf et OpenHTMLtoPDF (PDF), Apache POI (Excel) |
| **Tests** | JUnit, Mockito |

## Trois sujets que je peux expliquer

1. **Transformer une présence non signée en absence.** À la fin du cours, l'application constate elle-même les absences : le formateur n'a rien à ressaisir.
2. **Créer un planning en série.** Générer plusieurs semaines de cours d'un coup, sans les week-ends et sans dépasser le nombre d'heures prévu pour un module.
3. **Produire le même suivi en trois formats.** Un PDF à imprimer, un tableur à exploiter et un fichier CSV pour les financeurs, à partir des mêmes données.

## Auteur

**Mohamed Hasni** · Concepteur Développeur d'Applications (titre RNCP niveau 6) · [Mon profil](https://github.com/Mohasni)

Textes de présentation © 2026 Mohamed Hasni. L'application est le fruit d'un travail d'équipe : son code complet n'est pas diffusé, et les extraits sont publiés pour la lecture uniquement.
