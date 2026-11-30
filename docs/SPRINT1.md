# Sprint 1 – Drone et pattern Strategy

## Planification

Vélocité prévisionnelle : **26 points**. Engagé : **25 points**. Estimations en Planning Poker (Fibonacci).

| US  | Je veux…                                                         | Points | Branche  |
|-----|------------------------------------------------------------------|--------|----------|
| US1 | un espace de vol 3D (X, Y, Z) avec des limites                   | 2      | `kylian` |
| US2 | faire décoller et atterrir le drone                              | 3      | `kylian` |
| US3 | déplacer le drone (horizontal, vertical, diagonal) et le tourner | 5      | `kylian` |
| US4 | maintenir le drone en vol stationnaire                           | 1      | `mikail` |
| US5 | ramener le drone à son point de départ puis atterrir            | 3      | `mikail` |
| US6 | piloter le drone par coordonnées (X, Y, Z)                       | 5      | `mikail` |
| US7 | une CI qui compile, teste et mesure la couverture                | 3      | `mikail` |
| US8 | tester le drone et comparer la couverture avant/après            | 3      | `mikail` |

Tableau Trello : `To Do` → `In Progress` → `To Test` → `Done`. Une carte passe en `To Test` quand la
branche est poussée, puis en `Done` quand la CI est verte sur `main` après le merge.

## Commandes du drone

| Commande | Effet |
|---|---|
| `decollage()` | passe en vol et monte à z = 1 |
| `A` | avance d'une case selon l'orientation (8 orientations, diagonales comprises) |
| `G` / `D` | pivote de 45° à gauche / à droite |
| `H` / `B` | monte / descend d'une case |
| `S` | vol stationnaire : la position ne change pas |
| `allerA(x, y, z)` | vérifie la cible, règle l'altitude puis vole en ligne droite ou en diagonale |
| `retourDepart()` | rejoint la verticale du départ puis atterrit |
| `atterrir()` | descend jusqu'au sol (z = 0) |

Toute commande hors de l'espace de vol, ou donnée au sol, lève une `DeplacementException`
et le drone ne bouge pas.

## Pattern Strategy

Chaque type de robot a sa propre stratégie, et son manager lui délègue les déplacements :

- tondeuse : `RobotManager` → `StrategieDeplacement` (`DeplacementStandard`, `DeplacementRapide`) ;
- drone : `RobotVolantManager` → `StrategieDeplacementAerien` (`DeplacementAerien`).

Le drone a sa propre interface `IRobotVolant` : `IRobot` est en 2D, l'y forcer violerait la
ségrégation des interfaces. Le code de la tondeuse n'a pas été modifié.

## Tests et couverture (JaCoCo)

| Mesure              | Code fourni | Début de sprint (`kylian`) | Fin de sprint (`mikail`) |
|---------------------|-------------|----------------------------|--------------------------|
| Tests unitaires     | 9           | 10                         | **36**                   |
| Couverture lignes   | 66,9 %      | 39,4 %                     | **82,6 %**               |
| Couverture branches | 69,0 %      | 36,1 %                     | **77,7 %**               |

La couverture baisse en début de sprint car le code du drone était ajouté sans tests.
Le code restant non couvert est celui fourni pour la tondeuse (`FileReader`, `ReadFile`, `Aspirateur`).
