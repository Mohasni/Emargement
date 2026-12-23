# Conception

Le projet a commencé par un sprint entier consacré à la conception, avant le développement. Nous l'avons menée en équipe, à partir d'un cahier des charges remis par notre formateur.

```mermaid
flowchart LR
    A[Cahier des charges] --> B[Personas] --> C[Règles métier]
    C --> D[Cas d'utilisation] --> E[User stories]
    E --> F[Arborescence] --> G[Maquettes]
    G --> H[Modèle de données] --> I[Développement par sprint]
```

**Sommaire** : [Le besoin](#le-besoin) · [Les personas](#les-personas) · [Les cas d'utilisation](#les-cas-dutilisation) · [Les règles métier](#les-règles-métier) · [Les user stories](#les-user-stories) · [L'arborescence](#larborescence) · [Les maquettes](#les-maquettes) · [Le modèle de données](#le-modèle-de-données) · [Les cycles de vie](#les-cycles-de-vie) · [Le parcours d'une présence](#le-parcours-dune-présence)

## Le besoin

Dans un centre de formation, la présence se suit souvent sur des feuilles de papier signées chaque demi-journée.

| Avec le papier | Ce que l'application doit apporter |
|---|---|
| Des feuilles perdues ou abîmées | Des présences enregistrées et consultables à tout moment |
| Une saisie manuelle longue | Des feuilles créées automatiquement à partir du planning |
| Des absences découvertes trop tard | Des absences détectées à la fin du cours, avec rappel |
| Des dossiers longs à préparer pour les financeurs | Des exports prêts en PDF, Excel et CSV |

## Les personas

Trois profils fictifs ont guidé nos choix.

| Persona | Situation | Ce qu'il lui faut |
|---|---|---|
| **Lucas, 21 ans**, stagiaire | Signe deux fois par jour, presque toujours depuis son téléphone | Signer en quelques secondes, voir son historique et l'état de ses justificatifs |
| **Thomas, 38 ans**, formateur | Suit plusieurs promotions et veut garder son temps pour enseigner | Voir la liste du groupe en direct, corriger un oubli sans interrompre son cours |
| **Valérie, 44 ans**, responsable administrative | Prépare les bilans de présence pour les financeurs | Tout centraliser, filtrer, exporter et garder une trace des actions |

## Les cas d'utilisation

Vue simplifiée du diagramme de conception.

```mermaid
flowchart LR
    S(["Stagiaire"])
    F(["Formateur"])
    A(["Administrateur"])

    subgraph Présence
        P1["Signer sa présence"]
        P2["Consulter son historique"]
        P3["Suivre la feuille d'un cours"]
        P4["Corriger une présence"]
    end
    subgraph Absences
        J1["Déposer un justificatif"]
        J2["Accepter ou refuser un justificatif"]
    end
    subgraph Organisation
        O1["Gérer formations et modules"]
        O2["Gérer sessions et inscriptions"]
        O3["Construire le planning"]
        O4["Gérer les comptes"]
    end
    subgraph Suivi
        E1["Exporter les présences"]
        E2["Consulter le journal d'activité"]
    end

    S --> P1 & P2 & J1
    F --> P3 & P4 & J2
    A --> P3 & J2 & O1 & O2 & O3 & O4 & E1 & E2
```

Le cahier des charges citait aussi les organismes financeurs. Leur besoin est couvert par un export dédié, sans compte dans l'application.

## Les règles métier

Quarante règles ont été écrites avant le code. Voici celles qui ont le plus structuré l'application.

| Thème | Règle |
|---|---|
| Accès | Il faut être connecté, et chaque utilisateur a un seul rôle |
| Sessions | Une session appartient à une seule formation ; une formation peut avoir plusieurs sessions |
| Inscriptions | Un stagiaire peut suivre plusieurs sessions, mais n'est inscrit qu'une fois à chacune |
| Émargement | Une signature est attendue par demi-journée, horodatée et rattachée à un compte |
| Retards | Au-delà d'une marge réglable (15 minutes au départ), la présence est notée en retard et le formateur est prévenu |
| Absences | Le stagiaire a un délai réglable (48 heures au départ) pour déposer un justificatif, avec un rappel |
| Exports | Les présences sortent en PDF, en Excel et dans un format destiné aux financeurs |

La marge et le délai sont des **paramètres** : un administrateur peut les changer sans modifier le code.

## Les user stories

Le travail a été découpé en huit sprints et une centaine de user stories.

| Sprint | Thème | Exemples |
|---|---|---|
| 1 | Conception | Personas, arborescence, maquettes, modèle de données |
| 2 | Comptes et connexion | Connexion, rôles, profil, journal d'activité |
| 3 | Formations et sessions | Formations, modules, sessions, inscriptions |
| 4 | Créneaux et émargement | Planning, signature, retard, absence automatique |
| 5 | Absences et justificatifs | Dépôt, modification, validation, refus |
| 6 | Notifications | Rappels, retards, délais réglables |
| 7 | Exports et statistiques | PDF, Excel, financeurs, historique des exports |
| 8 | Tests et qualité | Tests unitaires, documentation, recette |

Exemple de user story détaillée :

> **En tant qu'administrateur**, **je veux** créer une série de cours en une seule fois, **afin de** ne pas saisir chaque jour à la main.
> - Je choisis une date de début, une date de fin et un horaire.
> - Les week-ends sont ignorés.
> - La création est refusée si elle dépasse le nombre d'heures du module.
> - La création est refusée si un cours existe déjà sur la même demi-journée.

Le code correspondant est dans les [extraits](../extraits/front-end/planningEnSerie.js).

## L'arborescence

Chaque rôle a son propre menu : personne ne voit d'écran qui ne le concerne pas.

```mermaid
flowchart TD
    H[Connexion] --> A[Administrateur]
    H --> F[Formateur]
    H --> S[Stagiaire]
    A --> A1["Tableau de bord<br/>Utilisateurs<br/>Formations<br/>Sessions<br/>Créneaux<br/>Émargement<br/>Absences<br/>Exports<br/>Notifications<br/>Journal d'activité<br/>Paramètres"]
    F --> F1["Tableau de bord<br/>Mes sessions<br/>Mes créneaux<br/>Émargements<br/>Mes stagiaires<br/>Absences<br/>Notifications"]
    S --> S1["Tableau de bord<br/>Mes émargements<br/>Mes créneaux<br/>Ma formation<br/>Mes absences<br/>Notifications"]
```

## Les maquettes

Les écrans ont été dessinés sur Figma pour les trois rôles. Un même code couleur revient partout : **vert** pour présent ou validé, **jaune** pour en attente ou en retard, **rouge** pour absent ou refusé.

| Feuille d'émargement | Absences, côté formateur |
|---|---|
| ![Maquette de la feuille d'émargement](maquettes/feuille-emargement.png) | ![Maquette de la gestion des absences](maquettes/absences-formateur.png) |

| Exports | Espace du stagiaire |
|---|---|
| ![Maquette des exports](maquettes/exports.png) | ![Maquette de l'espace stagiaire](maquettes/espace-stagiaire.png) |

### De la maquette à l'écran

| Maquette du planning | Écran réalisé |
|---|---|
| ![Maquette du planning](maquettes/planning.png) | ![Planning réalisé](../captures/planning.png) |

La structure est restée la même : calendrier de la semaine, pause de midi visible, liste des cours en dessous. L'application finale propose en plus un thème sombre.

## Le modèle de données

Vue simplifiée du domaine, limitée aux entités principales.

```mermaid
erDiagram
    FORMATION ||--o{ MODULE : "est découpée en"
    FORMATION ||--o{ SESSION : "est donnée en"
    SESSION }o--o{ UTILISATEUR : "est animée par"
    SESSION ||--o{ INSCRIPTION : "accueille"
    UTILISATEUR ||--o{ INSCRIPTION : "s'inscrit par"
    SESSION ||--o{ CRENEAU : "est planifiée en"
    MODULE |o--o{ CRENEAU : "est enseigné pendant"
    CRENEAU ||--o{ EMARGEMENT : "attend"
    UTILISATEUR ||--o{ EMARGEMENT : "signe"
    EMARGEMENT ||--o| ABSENCE : "peut devenir"
    ABSENCE ||--o| JUSTIFICATIF : "est expliquée par"
```

Trois décisions importantes :

- **L'émargement existe avant la signature.** Dès qu'un cours est créé, chaque inscrit a une ligne « en attente ». Une présence manquante est donc une ligne visible, pas un vide à deviner.
- **L'absence est séparée de l'émargement.** L'un dit ce qui s'est passé pendant le cours, l'autre suit la justification, qui a sa propre durée de vie.
- **Une session peut avoir plusieurs formateurs.** Le modèle a évolué en cours de projet pour coller à la réalité d'une formation.

## Les cycles de vie

### Un émargement

```mermaid
stateDiagram-v2
    state "En attente" as attente
    state "Présent" as present
    state "En retard" as retard
    state "Absent" as absent
    [*] --> attente : cours créé
    attente --> present : signature à l'heure
    attente --> retard : signature après la marge
    attente --> absent : cours terminé sans signature
```

### Une absence

```mermaid
stateDiagram-v2
    state "Non justifiée" as non
    state "En attente de décision" as attente
    state "Justifiée" as oui
    state "Délai dépassé" as depasse
    [*] --> non : absence constatée
    non --> attente : justificatif déposé
    attente --> oui : accepté
    attente --> non : refusé
    non --> depasse : fin du délai
```

## Le parcours d'une présence

```mermaid
sequenceDiagram
    actor A as Administrateur
    participant App as Application
    actor S as Stagiaire
    actor F as Formateur

    A->>App: Crée un cours au planning
    App->>App: Prépare une ligne par stagiaire inscrit
    alt Le stagiaire signe
        S->>App: Signe sa présence
        App->>App: Compare l'heure à la marge autorisée
        opt Signature tardive
            App-->>F: Notification de retard
        end
    else Aucune signature à la fin du cours
        App->>App: Note l'absence automatiquement
        App-->>S: Rappel si rien n'est déposé
        S->>App: Dépose un justificatif
        App-->>F: Justificatif à traiter
        F->>App: Accepte ou refuse
    end
```

---

[Retour à la présentation](../README.md) · [Architecture](architecture.md) · [Extraits de code](../extraits/README.md)
