# Gestion des expéditions de colis

Application Java de gestion et de suivi des expéditions de colis, développée dans le cadre du module **Design Patterns** de la filière Génie Logiciel et Systèmes Informatiques Distribués (GLSID).

Le projet met en pratique cinq design patterns  **Strategy, Adapter, State, Observer et Decorator** — ainsi que la **programmation orientée aspect (AOP)** avec AspectJ. Une interface graphique JavaFX permet de manipuler le modèle métier et de visualiser les résultats des opérations.


## Sommaire

- [Fonctionnalités](#fonctionnalités)
- [Technologies utilisées](#technologies-utilisées)
- [Architecture et conception UML](#architecture-et-conception-uml)
- [Design patterns et résultats d'exécution](#design-patterns-et-résultats-dexécution)
- [Programmation orientée aspect](#programmation-orientée-aspect)
- [Interface graphique JavaFX](#interface-graphique-javafx)
- [Installation et exécution](#installation-et-exécution)
- [Limites et perspectives](#limites-et-perspectives)
- [Auteur](#auteur)

## Fonctionnalités

- Création d'une expédition à partir d'un colis identifié par une référence et un poids.
- Construction d'un itinéraire composé de tronçons reliant des sites logistiques (dépôts, centres de tri et points relais).
- Validation de la continuité de l'itinéraire, du poids et des distances.
- Sélection et remplacement des politiques tarifaires Standard et Express.
- Réutilisation d'un ancien calculateur de prix à l'aide d'un adaptateur.
- Ajout d'options tarifaires cumulables : suivi renforcé et manutention spéciale.
- Gestion du cycle de vie de l'expédition : préparation, transit et livraison.
- Notification des observateurs lors des changements d'état.
- Journalisation des opérations et contrôle d'accès selon les rôles `AGENT` et `CLIENT`.
- Interface graphique pour préparer une expédition, estimer son coût et suivre son état.

## Architecture et conception UML

### Organisation du code

Organisation des packages telle que documentée dans le rapport :

```text
src/main/java/com/zouhari/gestionexpeditions/
├── model/
│   ├── strategy/       # Politiques tarifaires
│   ├── adapter/        # Adaptation du calculateur historique
│   ├── state/          # États de l'expédition
│   ├── observer/       # Notifications et abonnements
│   └── decorator/      # Options tarifaires
├── aspects/            # Journalisation et sécurité
├── security/           # Rôles et contexte utilisateur
└── frontnd/            # Interface JavaFX (ExpeditionApp)
```

La classe `Main` sert de point d'entrée pour les démonstrations en console.

### Diagramme de classes du modèle métier

Le modèle s'articule autour de `Expedition`, `Colis`, `Troncon` et `Site`. Les stratégies tarifaires, les états, les observateurs et les décorateurs isolent les différentes responsabilités du système.

![Diagramme UML du modèle métier et des design patterns](images/uml-modele-metier.webp)

### Diagramme de classes des aspects

`LoggingAspect` journalise les appels du modèle métier. `SecurityAspect` protège les opérations sensibles en consultant le rôle courant dans `SecurityContext`.

![Diagramme UML de la programmation orientée aspect](images/uml-aspects.webp)

## Design patterns et résultats d'exécution

| Pattern | Classes et interfaces principales | Objectif |
| --- | --- | --- |
| Strategy | `PolitiqueTarifaire`, `TarifStandard`, `TarifExpress` | Changer l'algorithme de calcul du coût |
| Adapter | `TarifAdapter`, `AncienCalculateur` | Rendre compatible un calculateur existant |
| State | `EtatExpedition`, `Preparation`, `EnTransit`, `Livree` | Encadrer les opérations et transitions d'état |
| Observer | `ExpeditionObserver`, `TableauDeBord`, `ServiceInformationClient` | Notifier les composants abonnés |
| Decorator | `TarifDecorator`, `SuiviRenforce`, `ManutentionSpeciale` | Ajouter dynamiquement des options cumulables |

### 1. Strategy — Politiques tarifaires

Chaque tronçon délègue le calcul du coût à une implémentation de `PolitiqueTarifaire`. La méthode `setPolitiqueTarifaire()` permet de changer de stratégie sans modifier la classe `Troncon`.

Pour un poids `p` en kilogrammes et une distance `d` en kilomètres :

| Politique | Formule (DH) | Résultat pour 2,5 kg et 90 km |
| --- | --- | ---: |
| Standard | `5 + 0.08 * d + 1.50 * p` | 15,95 DH |
| Express | `10 + 0.12 * d + 2 * p` | 25,80 DH |

![Test du changement de stratégie tarifaire](images/01-strategy.webp)

### 2. Adapter — Intégration d'un ancien calculateur

`TarifAdapter` implémente `PolitiqueTarifaire` et délègue le calcul à `AncienCalculateur.prixCentimes()`. Il convertit le poids en grammes et le résultat en dirhams.

Le calculateur historique est simulé par la formule `500 + 8 * d + 0.15 * g`, arrondie à l'entier, où `g` représente le poids en grammes. Il ne s'agit pas d'un calculateur réel.

Le scénario Casablanca–Rabat (90 km), puis Rabat–Kénitra (45 km), donne un coût de **36,35 DH** avec Standard puis Express et de **28,30 DH** après remplacement du deuxième tarif par l'adaptateur.

![Test de l'estimation du coût et de l'adaptateur](images/02-expedition-adapter.webp)

### 3. State — Cycle de vie de l'expédition

Le comportement de l'expédition est délégué à son état courant. Les transitions non autorisées provoquent une exception sans modifier l'état.

```mermaid
stateDiagram-v2
    [*] --> Preparation
    Preparation --> EnTransit : expedier()
    EnTransit --> Livree : confirmerLivraison()
    Livree --> [*]
```

| État | Ajouter un tronçon | Expédier | Confirmer la livraison |
| --- | --- | --- | --- |
| Préparation | Autorisé | Si itinéraire valide et rôle AGENT | Refusé |
| En transit | Refusé | Refusé | Si rôle AGENT |
| Livrée | Refusé | Refusé | Refusé |

La capture confirme le refus de modification de l'itinéraire après l'expédition et le refus d'une nouvelle expédition après livraison.

![Test des transitions et des opérations interdites](images/03-state.webp)

### 4. Observer — Notifications

`Expedition` maintient une liste d'observateurs. Les méthodes `addObserver()` et `removeObserver()` permettent de gérer les abonnements. Lors d'une transition réussie, `notifyObservers()` appelle `update(this)` sur les observateurs abonnés.

Le tableau de bord et le service d'information client reçoivent la notification de mise en transit. Après le désabonnement du service client, seul le tableau de bord reçoit la notification de livraison.

![Test des notifications et du désabonnement](images/04-observer.webp)

### 5. Decorator — Options cumulables

`TarifDecorator` enveloppe une politique tarifaire existante. Les décorateurs peuvent être combinés sans modifier les classes métier.

| Option | Supplément |
| --- | ---: |
| Suivi renforcé | +3 DH |
| Manutention spéciale | +7 DH |

Exemple d'ajout des deux options sur un même tronçon :

```java
t1.setPolitiqueTarifaire(
    new SuiviRenforce(t1.getPolitiqueTarifaire()));
t1.setPolitiqueTarifaire(
    new ManutentionSpeciale(t1.getPolitiqueTarifaire()));
```

| Scénario | Coût total |
| --- | ---: |
| Sans options | 36,35 DH |
| Avec suivi renforcé | 39,35 DH |
| Avec les deux options | 46,35 DH |

![Test du cumul des options tarifaires](images/05-decorator.webp)

## Programmation orientée aspect

Les aspects sont tissés à la compilation avec AspectJ. Cela permet d'intercepter les appels des objets du modèle, y compris ceux instanciés directement avec `new`, sans proxy Spring.

### LoggingAspect

- Pointcut ciblant les méthodes du package `model` et de ses sous-packages.
- Advice `@Around` pour exécuter `proceed()` et journaliser le succès ou l'exception.
- Propagation de l'exception d'origine.

### SecurityAspect

- Advice `@Before` appliqué à `expedier()` et `confirmerLivraison()`.
- Consultation du rôle courant via `SecurityContext`.
- Déclenchement d'une `SecurityException` lorsque le rôle n'est pas `AGENT`.
- Priorité de l'aspect de journalisation permettant de tracer également les refus d'accès.

### Résultats du contrôle d'accès

| Opération | Rôle | Résultat observé | État obtenu |
| --- | --- | --- | --- |
| Expédier | CLIENT | Refusé | Préparation |
| Expédier | AGENT | Succès | En transit |
| Confirmer la livraison | CLIENT | Refusé | En transit |
| Confirmer la livraison | AGENT | Succès | Livrée |

![Exécution AspectJ : journalisation, contrôle d'accès et BUILD SUCCESS](images/06-aop.webp)

## Interface graphique JavaFX

L'interface `ExpeditionApp` réutilise le modèle métier et les aspects existants. Elle permet de saisir le colis, de construire l'itinéraire, de sélectionner les tarifs et les options, de consulter le coût et de simuler les opérations selon le rôle courant.

### Préparation et estimation du coût

Exemple avec un colis de 2,5 kg et deux tronçons de 90 km :

| Tronçon | Tarif | Options | Montant |
| --- | --- | --- | ---: |
| Casablanca → Rabat | Standard | Suivi + manutention | 25,95 DH |
| Rabat → Kénitra | Express | Manutention | 32,80 DH |
| **Total** | | | **58,75 DH** |

![Interface JavaFX : préparation et estimation d'une expédition](images/07-javafx-preparation.webp)

### Refus d'une expédition avec le rôle CLIENT

L'état reste en préparation après la tentative d'expédition non autorisée.

![Interface JavaFX : tentative avec le rôle CLIENT](images/09-javafx-client.webp)

La console confirme le refus et sa journalisation par AspectJ :

![Trace de journalisation du refus d'accès](images/08-javafx-log.webp)

### Expédition et livraison avec le rôle AGENT

Le rôle `AGENT` permet de faire passer l'expédition en transit, puis de confirmer la livraison. Le coût reste inchangé.

| En transit | Livrée |
| --- | --- |
| ![Expédition en transit](images/10-javafx-transit.webp) | ![Expédition livrée](images/11-javafx-livraison.webp) |



Les commandes sont indiquées à partir des outils et plugins décrits dans le rapport ; elles restent à vérifier avec le `pom.xml` du dépôt.

## Limites et perspectives

Le projet constitue une démonstration pédagogique des design patterns et de l'AOP. Le rôle courant est simulé dans `SecurityContext` (CLIENT par défaut) : il ne s'agit pas d'un système d'authentification réel. Les notifications sont simulées par des messages console et le calculateur historique est également simulé.

Deux évolutions sont proposées dans le rapport, mais ne sont pas implémentées :

- **Builder** : faciliter la construction progressive d'expéditions complexes et la validation des éléments requis.
- **Factory Method** : centraliser la création des différentes politiques tarifaires.

## Auteur

**Dyae Errahmane ZOUHARI**

**Professeur :** Pr. Mohamed EL YOUSSFI  

