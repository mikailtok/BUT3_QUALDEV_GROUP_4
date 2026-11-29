package service;

import enumerations.EDeplacementAerien;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;

/** Contexte du pattern Strategy : délègue le déplacement au robot. */
public class RobotVolantManager {
    private final IRobotVolant robotVolant;

    public RobotVolantManager(IRobotVolant robotVolant) {
        if (robotVolant == null) {
            throw new IllegalArgumentException("Un robot est obligatoire");
        }
        this.robotVolant = robotVolant;
    }

    public void deplacement(EDeplacementAerien commande) throws DeplacementException {
        robotVolant.getStrategieDeplacementAerien().deplacer(robotVolant, commande);
    }

}
