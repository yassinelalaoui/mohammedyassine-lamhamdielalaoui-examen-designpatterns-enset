# Système de gestion des expéditions - Design Patterns

Projet Java 21/Maven pour l'examen Design Patterns GLSID ENSET 2026-2027.

## Fonctionnalités

Le modèle implémente Strategy (tarifs), Adapter (ancien calculateur), Decorator (options), State (cycle de vie) et Observer (notifications). Les opérations sensibles sont contrôlées par rôle et journalisées par `JournalisationService`, afin de rester testables sans dépendance à une interface graphique.

## Exécution

```bash
mvn clean verify
mvn javafx:run
```

## Structure

`src/main/java/ma/enset/logistique` contient le domaine, les patterns, les services et l'application JavaFX. `src/test` contient les tests. `docs/uml` contient les sources PlantUML.

## Traçabilité

| Exigence | Solution | Validation |
|---|---|---|
| a | Strategy | `TarificationTest` |
| b | Adapter | `TarificationTest` |
| c | State | `EtatExpeditionTest` |
| d | Observer | `ObserverTest` |
| e | Decorator | `TarificationTest` |
| f | Journalisation transversale | `SecuriteEtIntegrationTest` |
| g | Contrôle de rôle | `SecuriteEtIntegrationTest` |

Le rapport final indique séparément les preuves effectivement produites et les limitations de l'environnement.
