# Émargement

> Application web d'émargement numérique pour centres de formation : planning, signature des présences, absences, justificatifs et exports.

![Planning des créneaux](captures/planning.png)

**English summary.** Émargement is a full-stack attendance platform for training centres: scheduling, digital sign-in, absences, supporting documents and exports. It was built by a team with Java 17 / Spring Boot 4, React 19, PostgreSQL and Keycloak. This repository is a showcase: it presents the project and my contribution. The source code is private.

> **Dépôt vitrine.** Émargement est un projet d'équipe et son code est privé. Ce dépôt présente l'application et la partie que j'ai réalisée.

---

## En bref

| | |
|---|---|
| **Le besoin** | Remplacer les feuilles de présence papier et le suivi manuel des absences |
| **Utilisateurs** | Administrateur, formateur, stagiaire |
| **Cadre** | Projet en équipe, réalisé pendant ma formation de Concepteur Développeur d'Applications (2026) |
| **Mon rôle** | Développeur full-stack : près de la moitié du code, côté API et côté interface |

## Ce que fait l'application

- **Administrateur** : gère les comptes, les formations, les sessions et le planning, suit les présences et produit les exports.
- **Formateur** : consulte son planning, suit la feuille de présence de ses cours et traite les justificatifs.
- **Stagiaire** : consulte son planning, signe sa présence en ligne et justifie ses absences.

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

## Ma partie

J'ai travaillé sur toute la chaîne, de la base de données à l'écran, principalement sur ces modules.

### Planning et créneaux

Calendrier par semaine ou par mois, et création d'un cours isolé ou d'une série de cours jusqu'à une date de fin.

![Création d'un créneau](captures/creation-creneau.png)

### Absences et justificatifs

Suivi des absences, dépôt d'un justificatif par le stagiaire, puis validation ou refus, avec un écran adapté à chaque rôle.

![Suivi des absences d'un stagiaire](captures/mes-absences.png)

### Sessions et modules de formation

Une grande partie de la gestion des sessions, et le découpage des formations en modules, avec leur avancement.

![Liste des sessions](captures/sessions.png)

### Écrans d'émargement

La majeure partie des écrans de présence, conçus avec l'équipe : feuille du formateur et espace du stagiaire.

| Feuille de présence du formateur | Espace du stagiaire |
|---|---|
| ![Feuille de présence](captures/feuille-presence.png) | ![Espace du stagiaire](captures/espace-stagiaire.png) |

### Exports et affichage mobile

Exports des présences en PDF, en Excel et en CSV pour les organismes financeurs, et adaptation de l'interface aux petits écrans.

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

Textes de présentation © 2026 Mohamed Hasni. L'application est le fruit d'un travail d'équipe et son code n'est pas diffusé ici.
