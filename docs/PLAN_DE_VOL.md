# Piloter le drone avec un fichier

```bash
java -cp target/classes start.DemarreDroneFichier [fichier]
```

Sans argument, `src/main/resources/drone.txt` est exécuté.

## Format

```
# Les lignes vides et celles qui commencent par # sont ignorées.
5 5 5          # espace de vol : xMax yMax zMax
2 2 0 N        # départ au sol : x y z orientation (N, NE, E, SE, S, SW, W, NW)
DECOLLER
DAHH           # commandes : A avancer, G/D pivoter de 45°, H/B monter/descendre, S stationnaire
ALLER 5 5 4    # pilotage par coordonnées
RETOUR         # retour au point de départ puis atterrissage
```

Autre instruction : `ATTERRIR`. Majuscules et minuscules sont acceptées.

## Erreurs

- Fichier mal écrit : `Fichier invalide : Ligne 4 : Commande inconnue : V`.
- Déplacement impossible (hors de l'espace de vol, ou drone au sol) : le plan s'arrête et le drone
  garde sa dernière position valide.

## Fichiers d'exemple

Dans `src/test/resources/plans`, vérifiés par `TestPlansExemples` :

| Fichier | Résultat attendu |
|---|---|
| `diagonales.txt` | vol en diagonale puis atterrissage en (3, 3, 0) |
| `hors-limites.txt` | plan interrompu au plafond, drone en (1, 1, 2) |
| `invalide.txt` | `Fichier invalide : Ligne 5 : 4 élément(s) attendu(s), 3 trouvé(s)` |

```bash
java -cp target/classes start.DemarreDroneFichier src/test/resources/plans/diagonales.txt
```

## Conception

`LecteurPlanDeVol` transforme chaque ligne en `IInstructionVol` (pattern Commande), puis
`RobotVolantManager.executer` les exécute dans l'ordre. Ajouter un mot-clé ne demande qu'un `case`
dans le lecteur : le drone, le manager et les stratégies ne changent pas.
