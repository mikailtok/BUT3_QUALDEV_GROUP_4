package strategie;

import enumerations.EDeplacementAerien;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;

/** Contrat Strategy : exécute une commande sur le robot. */
public interface StrategieDeplacementAerien {
    void deplacer(IRobotVolant robotVolant, EDeplacementAerien commande) throws DeplacementException;
}
