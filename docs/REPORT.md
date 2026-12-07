# Rapport académique - synthèse

## Informations
Mohammed Yassine Lamhamdi El Alaoui - ENSET Mohammedia - GLSID - Design Patterns - Pr. Youssfi - 2026-2027.

## Conception
Le domaine sépare les entités (`Colis`, `Site`, `Troncon`, `Expedition`) des variations de calcul et des comportements d'état. Strategy rend la tarification interchangeable. Adapter isole l'API historique en centimes et en grammes. Decorator compose les options sans modifier les tarifs. State encapsule les transitions et garantit qu'une opération refusée ne modifie pas l'expédition. Observer diffuse les changements réussis.

## Sécurité et journalisation
`ContexteSecurite` représente le rôle de démonstration AGENT/CLIENT. `SecurityAspect` refuse les transitions sans rôle AGENT. `LoggingAspect` journalise les méthodes avec SUCCESS ou EXCEPTION. Le tissage au chargement est activé pendant les tests.

## Tests
Les tests couvrent les formules Standard, Express et Adapter, le cumul +3 DH/+7 DH, les transitions et refus State, l'abonnement/désabonnement Observer et le scénario sécurisé. Les résultats doivent être régénérés par `mvn clean verify` dans l'environnement de livraison.

## Améliorations proposées
Builder pour construire une expédition cohérente, Factory pour centraliser le choix des politiques et Command pour historiser les opérations. Ces trois améliorations sont proposées et non déclarées comme implémentées.

## Limites honnêtes
Le PDF original de deux pages a été lu. L'interface JavaFX permet de créer et suivre une expédition, mais ses scénarios n'ont pas été automatisés. Une capture native de l'état initial a été créée par JavaFX `Scene.snapshot` et intégrée au rapport. Playwright MCP n'est pas disponible ; aucune capture navigateur n'est prétendue.
