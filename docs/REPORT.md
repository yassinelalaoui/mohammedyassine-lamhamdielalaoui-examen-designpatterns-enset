# Rapport académique - synthèse

## Informations
Mohammed Yassine Lamhamdi El Alaoui - ENSET Mohammedia - GLSID - Design Patterns - Pr. Youssfi - 2026-2027.

## Conception
Le domaine sépare les entités (`Colis`, `Site`, `Troncon`, `Expedition`) des variations de calcul et des comportements d'état. Strategy rend la tarification interchangeable. Adapter isole l'API historique en centimes et en grammes. Decorator compose les options sans modifier les tarifs. State encapsule les transitions et garantit qu'une opération refusée ne modifie pas l'expédition. Observer diffuse les changements réussis.

## Sécurité et journalisation
`SecuriteService` représente le rôle de démonstration AGENT/CLIENT. L'accès aux opérations sensibles exige AGENT et l'exception conserve l'état. `JournalisationService` fournit le format de journal attendu ; une intégration AspectJ complète reste à finaliser si le tissage est exigé par le sujet original.

## Tests
Les tests couvrent les formules Standard, Express et Adapter, le cumul +3 DH/+7 DH, les transitions et refus State, l'abonnement/désabonnement Observer et le scénario sécurisé. Les résultats doivent être régénérés par `mvn clean verify` dans l'environnement de livraison.

## Améliorations proposées
Builder pour construire une expédition cohérente, Factory pour centraliser le choix des politiques et Command pour historiser les opérations. Ces trois améliorations sont proposées et non déclarées comme implémentées.

## Limites honnêtes
Le PDF original, Playwright MCP et une session de capture JavaFX native ne sont pas accessibles dans l'environnement courant ; aucune capture ni aucun résultat non exécuté n'est présenté comme preuve.
