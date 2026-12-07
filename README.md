# Système de gestion des expéditions - Design Patterns

Projet Java 21/Maven pour l'examen Design Patterns GLSID ENSET 2026-2027.

## Fonctionnalités

Le modèle implémente Strategy, Adapter, Decorator, State et Observer. `SecurityAspect` protège les transitions sensibles et `LoggingAspect` journalise les méthodes du modèle. Le tissage au chargement est configuré dans `META-INF/aop.xml` pour Surefire et JavaFX.

## Exécution

```bash
mvn clean verify
mvn javafx:run
```

## Structure

`src/main/java/ma/enset/logistique` contient le domaine, les patterns, les services et l'application JavaFX. `src/test` contient les tests. `docs/uml` contient les sources PlantUML.

L'interface permet la création d'un colis, l'ajout et la suppression de tronçons, la sélection de trois tarifs et des options, l'estimation, les transitions, le choix du rôle de démonstration et l'affichage des événements. Le lancement `mvn javafx:run` a été observé sans erreur ; les interactions graphiques n'ont pas été automatisées.

Les diagrammes générés (`docs/uml/*.svg` et `*.png`) et une capture native du tableau de bord (`docs/screenshots/21-javafx-dashboard.png`) sont inclus. Pour reproduire cette capture sous Windows : définir `LOGISTIQUE_CAPTURE=docs/screenshots/21-javafx-dashboard.png` puis lancer `mvn javafx:run`.

## Traçabilité

| Exigence | Solution | Validation |
|---|---|---|
| a | Strategy | `TarificationTest` |
| b | Adapter | `TarificationTest` |
| c | State | `EtatExpeditionTest` |
| d | Observer | `ObserverTest` |
| e | Decorator | `TarificationTest` |
| f | `LoggingAspect` | `AspectRefusTest` et logs de `mvn clean verify` |
| g | `SecurityAspect` | `AspectRefusTest`, `SecuriteEtIntegrationTest` |

Le rapport final indique séparément les preuves effectivement produites et les limitations de l'environnement.
