# Diagramme de classes

En vert : classes ajoutées au sprint 1 pour le drone. En bleu : pilotage du drone par fichier.
Le reste est le code de la tondeuse, inchangé.
Version image : [uml.png](uml.png).

```mermaid
classDiagram
    direction TB

    class IRobot {
        <<interface>>
        +getSens() EDirection
        +setSens(EDirection)
        +getCaseFinale() Case
        +setCaseFinale(Case)
        +getGrille() Grille
        +getStrategieDeplacement() StrategieDeplacement
    }
    class Tondeuse {
        -Grille pelouse
        -Case caseDepart
        -Case caseFinale
        -EDirection sens
        -EModeDeplacement modeDeplacement
        +setModeDeplacement(EModeDeplacement)
    }
    class Aspirateur
    class RobotManager {
        -IRobot robot
        +deplacement(EDeplacement)
    }
    class StrategieDeplacement {
        <<interface>>
        +deplacer(IRobot, EDeplacement)
    }
    class DeplacementStandard {
        #nombreCasesParAvance() int
    }
    class DeplacementRapide {
        #nombreCasesParAvance() int
    }
    class Grille {
        +getCase(int, int) Case
        +getTaille() int
    }
    class Case {
        +getX() int
        +getY() int
    }
    class EDirection {
        <<enum>>
        NORTH
        EAST
        SOUTH
        WEST
    }
    class EDeplacement {
        <<enum>>
        A
        G
        D
    }
    class EModeDeplacement {
        <<enum>>
        STANDARD
        RAPIDE
    }

    class IRobotVolant {
        <<interface>>
        +getSens() EDirectionAerien
        +setSens(EDirectionAerien)
        +getMode() EModeDrone
        +setEtat(EModeDrone)
        +getCaseDepart() Case3D
        +getCaseFinale() Case3D
        +setCaseFinale(Case3D)
        +getEspaceVol() EspaceVol
        +getStrategieDeplacementAerien() StrategieDeplacementAerien
    }
    class Drone {
        -EspaceVol air
        -Case3D caseDepart
        -Case3D caseFinale
        -EDirectionAerien sens
        -EModeDrone etat
    }
    class RobotVolantManager {
        -IRobotVolant robotVolant
        +deplacement(EDeplacementAerien)
        +decollage()
        +atterrir()
        +allerA(int, int, int)
        +retourDepart()
        +executer(List~IInstructionVol~)
    }
    class IInstructionVol {
        <<interface>>
        +executer(RobotVolantManager)
    }
    class PlanDeVol {
        <<record>>
        +Drone drone
        +List~IInstructionVol~ instructions
    }
    class LecteurPlanDeVol {
        +lire(Path) PlanDeVol
        +parser(List~String~) PlanDeVol
    }
    class StrategieDeplacementAerien {
        <<interface>>
        +deplacer(IRobotVolant, EDeplacementAerien)
        +allerA(IRobotVolant, Case3D)
    }
    class DeplacementAerien {
        -avancer(IRobotVolant, int)
        -tourner(IRobotVolant, int)
        -gererHauteur(IRobotVolant, int)
    }
    class EspaceVol {
        +getCase(int, int, int) Case3D
        +getTaille() int
    }
    class Case3D {
        +getX() int
        +getY() int
        +getZ() int
    }
    class EDirectionAerien {
        <<enum>>
        NORTH
        NORTHEAST
        EAST
        SOUTHEAST
        SOUTH
        SOUTHWEST
        WEST
        NORTHWEST
        +getDx() int
        +getDy() int
        +depuis(int, int) EDirectionAerien
        +fromCode(String) EDirectionAerien
    }
    class EDeplacementAerien {
        <<enum>>
        A avancer
        G gauche 45°
        D droite 45°
        H monter
        B descendre
        S stationnaire
        +fromCode(char) EDeplacementAerien
    }
    class EModeDrone {
        <<enum>>
        GROUND
        AIR
    }

    IRobot <|.. Tondeuse
    IRobot <|.. Aspirateur
    RobotManager --> IRobot
    RobotManager ..> EDeplacement
    Tondeuse --> Grille
    Tondeuse --> Case
    Tondeuse --> EDirection
    Tondeuse --> EModeDeplacement
    Tondeuse --> StrategieDeplacement
    Grille *-- Case
    StrategieDeplacement <|.. DeplacementStandard
    DeplacementStandard <|-- DeplacementRapide

    IRobotVolant <|.. Drone
    RobotVolantManager --> IRobotVolant
    RobotVolantManager ..> EDeplacementAerien
    Drone --> EspaceVol
    Drone --> Case3D
    Drone --> EDirectionAerien
    Drone --> EModeDrone
    Drone --> StrategieDeplacementAerien
    EspaceVol *-- Case3D
    StrategieDeplacementAerien <|.. DeplacementAerien
    LecteurPlanDeVol ..> PlanDeVol : crée
    PlanDeVol --> Drone
    PlanDeVol --> IInstructionVol
    RobotVolantManager ..> IInstructionVol

    style IRobotVolant fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style Drone fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style RobotVolantManager fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style StrategieDeplacementAerien fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style DeplacementAerien fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style EspaceVol fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style Case3D fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style EDirectionAerien fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style EDeplacementAerien fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style EModeDrone fill:#d4edda,stroke:#2e7d32,stroke-width:2px
    style IInstructionVol fill:#cfe2ff,stroke:#1d4ed8,stroke-width:2px
    style PlanDeVol fill:#cfe2ff,stroke:#1d4ed8,stroke-width:2px
    style LecteurPlanDeVol fill:#cfe2ff,stroke:#1d4ed8,stroke-width:2px
```

## Lecture des flèches

| Flèche | Nom UML | Exemple | Signification |
|---|---|---|---|
| `<\|..` pointillés + triangle | Réalisation | `Drone` → `IRobotVolant` | La classe implémente l'interface |
| `<\|--` trait plein + triangle | Héritage | `DeplacementRapide` → `DeplacementStandard` | La classe hérite (`extends`) |
| `-->` trait plein + flèche | Association | `RobotManager` → `IRobot` | La classe garde un attribut de ce type |
| `..>` pointillés + flèche | Dépendance | `RobotManager` → `EDeplacement` | La classe utilise ce type sans le stocker (paramètre) |
| `*--` losange plein | Composition | `EspaceVol` ◆ `Case3D` | L'espace crée et possède ses cases |

`DeplacementException` (non représentée) est levée par tout déplacement refusé.
