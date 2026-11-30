package strategie;

import enumerations.EDeplacementAerien;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Case3D;

/** Contrat Strategy : exécute une commande sur le robot. */
public interface StrategieDeplacementAerien {
    void deplacer(IRobotVolant robotVolant, EDeplacementAerien commande) throws DeplacementException;

    /** Pilotage par coordonnées : amène le drone jusqu'à la cible, case par case. */
    void allerA(IRobotVolant robotVolant, Case3D cible) throws DeplacementException;
}
