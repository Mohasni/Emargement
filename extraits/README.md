# Extraits de code

Six morceaux que j'ai écrits en grande partie, choisis pour ce qu'ils montrent. Le code complet reste privé.

Ils sont **adaptés pour la lecture** : raccourcis, parfois regroupés ou réécrits en fonctions simples, sans adresse, sans accès et sans donnée réelle. Les extraits Java et React ne fonctionnent donc pas seuls.

| Extrait | Ce qu'il montre |
|---|---|
| [`back-end/ModuleDates.java`](back-end/ModuleDates.java) | Refuser deux modules sur la même période : une requête de chevauchement et un message utile |
| [`back-end/PreparationEmargements.java`](back-end/PreparationEmargements.java) | Préparer la feuille de présence dès la création d'un cours, sans doublon |
| [`back-end/AbsencesAutomatiques.java`](back-end/AbsencesAutomatiques.java) | Une tâche planifiée qui transforme une présence non signée en absence |
| [`back-end/ExportPdf.java`](back-end/ExportPdf.java) | Produire un PDF d'une page par semaine à partir d'un modèle HTML, avec son empreinte |
| [`front-end/planningEnSerie.js`](front-end/planningEnSerie.js) | Générer plusieurs semaines de cours en respectant quatre règles métier |
| [`front-end/CalendrierCreneaux.jsx`](front-end/CalendrierCreneaux.jsx) | Intégrer FullCalendar dans un composant React |

## Essayer le planning en série

Cet extrait n'a aucune dépendance. Avec Node.js :

```bash
cd extraits/front-end
node --test
```

[Retour à la présentation](../README.md) · [Conception](../docs/conception.md) · [Architecture](../docs/architecture.md)
