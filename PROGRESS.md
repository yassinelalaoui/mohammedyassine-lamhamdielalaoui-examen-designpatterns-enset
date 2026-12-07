# Progression réelle

## 2026-12-07

- Dépôt existant vérifié : branche `main`, remote GitHub présent, aucun commit initial.
- Java 21.0.6, Maven 3.9.9 et Git 2.45.1 disponibles.
- PDF original reçu ensuite : deux pages lues et exigences vérifiées.
- Initialisation du projet en cours.
- Projet Maven compilé avec `mvn clean verify` : BUILD SUCCESS.
- 9 tests exécutés, 9 réussis, 0 échec, 0 erreur, 0 ignoré.
- Rapport PDF généré et vérifié par extraction : 4 pages, 4907 caractères.
- AspectJ activé par agent : contrôle de rôle et journalisation observés pendant les tests.
- Nouvelle validation `mvn clean verify` : 10 tests, 10 réussis, 0 échec.
- Interface JavaFX enrichie : création, itinéraire, tarifs, options, rôle, transitions et notifications.
- `mvn javafx:run` a démarré sans exception ; contrôle visuel bloqué par l'indisponibilité du canal natif.
- Changement de politique verrouillé après expédition ; `mvn clean verify` : 11 tests réussis, 0 échec.
- Ordre des aspects contrôlé : refus CLIENT journalisé comme exception, sans transition ni notification. `mvn clean verify` : 12 tests réussis, 0 échec.
- PlantUML 1.2026.10 : cinq diagrammes SVG/PNG générés et la syntaxe contrôlée.
- Capture native JavaFX du tableau de bord produite par `Scene.snapshot`, inspectée puis corrigée pour le contraste du titre.
- Rapport PDF enrichi des figures UML, résultats Surefire, capture native et extraits du code.
- PyAutoGUI 0.9.54 installé localement dans `.vendor` ; capture de la fenêtre JavaFX vérifiée dans `docs/screenshots/22-javafx-pyautogui.png`.
- Limitations : pas de capture Playwright/JavaFX native, pas de scénario GUI automatisé.
