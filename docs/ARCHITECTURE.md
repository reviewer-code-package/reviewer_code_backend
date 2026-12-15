# Architecture

Schémas de l'API de revue de code espacée, réalisés sur le modèle des exemples du sujet (en fin de document).

## 1. Carte des contextes

Chaque cercle est un contexte métier (un package de premier niveau), avec ses concepts principaux à l'intérieur. Les flèches indiquent qui dépend de qui.

![Carte des contextes](context-map.png)

| Contexte | Package | Concepts |
|---|---|---|
| Métrique | `metric` | `Metric`, `Threshold` (seuil), `MeasuredValue` (mesure), `Comparison` (sens `AT_LEAST` / `AT_MOST`) |
| Évaluation | `evaluation` | `Deviation` (écart, tolérance 20 %), `Conformity`, `Evaluation` |
| Fiche | `card` | `Card`, `Level`, `Tag`, `Waiver` (dérogation) |
| Session de revue | `reviewsession` | `ReviewSession`, sélection des fiches dues, revue d'une fiche |
| Utilisateur | `user` | `UserId`, `CurrentUserProvider` (utilisateur courant) |
| Notification | `notification` | `ReminderPreference` (heure choisie), `ReviewReminderNotifier` |

Le package `shared` (exceptions métier, `DateProvider`, gestion des erreurs REST, CORS) est transverse et n'apparaît pas sur la carte.

## 2. Architecture hexagonale

Le domaine est au centre et ne dépend de rien. Les cas d'usage l'orchestrent. Les adapters, à l'extérieur, relient l'application au monde : REST en entrée, stockage et services techniques en sortie. Les éléments en pointillés sont anticipés mais pas encore branchés.

![Architecture hexagonale](hexagonal-architecture.png)

- **Domaine** : entités et value objects, plus les **ports sortants** (interfaces) que le domaine définit et que les adapters implémentent.
- **Application** : un cas d'usage par action (`CreateCard`, `ReviewCard`…), qui est le port entrant appelé par les controllers.
- **Adapters** : controllers REST en entrée, implémentations en mémoire et techniques en sortie, et classes `*Configuration` qui assemblent les beans Spring.

## 3. Organisation d'une feature

Chaque feature garde ce découpage en interne (screaming architecture). Exemple avec `card/` :

```
card/
├── domain/
│   ├── Card, Level, Tag, Waiver      entités et value objects
│   └── CardRepository                port sortant
├── application/
│   ├── CreateCard                    port entrant (cas d'usage)
│   └── ListCards                     port entrant (cas d'usage)
└── adapters/
    ├── in/
    │   └── CardController            adapter primaire (REST)
    ├── out/
    │   └── InMemoryCardRepository    adapter secondaire (mémoire)
    └── config/
        └── CardConfiguration         assemblage des beans
```
