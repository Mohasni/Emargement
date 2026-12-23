# Architecture

Vue d'ensemble volontairement générale : ce document explique l'organisation du projet, pas les détails de son installation.

## Les grands blocs

```mermaid
flowchart LR
    N["Navigateur<br/>React"] -->|"requêtes avec jeton"| API["API REST<br/>Spring Boot"]
    N -->|connexion| K["Keycloak"]
    API -->|vérifie les jetons| K
    API --> BDD[("PostgreSQL")]
    API --> DOC["Documents<br/>PDF, Excel, CSV"]
```

| Bloc | Rôle |
|---|---|
| **React** | L'interface, avec un menu et des écrans propres à chaque rôle |
| **Spring Boot** | Les règles métier, les tâches automatiques et la production des documents |
| **Keycloak** | La connexion et les rôles, sans gérer nous-mêmes les mots de passe |
| **PostgreSQL** | Les données de l'application |

## Le back-end en couches

```mermaid
flowchart TD
    C["Controller<br/>reçoit la requête"] --> S["Service<br/>applique les règles métier"]
    S --> R["Repository<br/>lit et écrit les données"]
    R --> D[("Base de données")]
    S --> M["Mapper<br/>transforme l'entité en réponse"]
```

- **Une responsabilité par couche.** Les règles sont dans les services, ce qui permet de les tester sans lancer de serveur.
- **Des objets d'échange séparés des entités.** L'API renvoie des DTO produits avec MapStruct, et non les entités de la base.
- **Des erreurs traitées au même endroit.** Une ressource absente, un conflit ou une action interdite deviennent une réponse claire grâce à un gestionnaire global.

## Ce qui tourne tout seul

| Tâche planifiée | Effet |
|---|---|
| Fin des cours | Une présence non signée devient une absence |
| Délai de justification | Un rappel part, puis l'absence passe en « délai dépassé » |
| Nettoyage | Les anciennes notifications sont supprimées |

Voir l'extrait [AbsencesAutomatiques.java](../extraits/back-end/AbsencesAutomatiques.java).

## Le journal d'activité

Les actions importantes sont enregistrées grâce à une **annotation posée sur la méthode** et à la programmation par aspects. Le code métier n'est pas mélangé avec le code de traçabilité. Ce mécanisme a été réalisé en équipe.

## Les exports

```mermaid
flowchart LR
    P["Présences d'une session"] --> H["Modèle HTML<br/>Thymeleaf"] --> PDF["PDF<br/>une page par semaine"]
    P --> X["Apache POI"] --> XLS["Excel<br/>synthèse et historique"]
    P --> T["Texte structuré"] --> CSV["CSV<br/>financeurs"]
    PDF & XLS & CSV --> E["Empreinte SHA-256<br/>et historique"]
```

Une empreinte est enregistrée avec chaque export. Elle permet de comparer un fichier avec celui qui a été produit à l'origine.

Voir l'extrait [ExportPdf.java](../extraits/back-end/ExportPdf.java).

## Le front-end

| Dossier | Contenu |
|---|---|
| Pages | Un écran par fonctionnalité |
| Composants | Regroupés par domaine : créneaux, absences, sessions, formations, exports |
| Layouts | La navigation propre à chaque rôle |
| Utilitaires | Formatage des dates, messages d'erreur, délai de recherche |

Les formulaires utilisent Formik et Yup, le calendrier FullCalendar, et l'interface Tailwind CSS avec un thème clair et un thème sombre.

## Les outils de l'équipe

- **Git** : une branche par fonctionnalité et des pull requests.
- **Scrum** : sprints de deux semaines et tableau de suivi.
- **Tests** : JUnit et Mockito pour les services.
- **Docker** : préparation des images du front-end et du back-end.

---

[Retour à la présentation](../README.md) · [Conception](conception.md) · [Extraits de code](../extraits/README.md)
