package service;

import enumerations.EDeplacementAerien;
import enumerations.EModeDrone;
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

    public void decollage(){
        if (robotVolant.getMode() == EModeDrone.GROUND){
            robotVolant.setEtat(EModeDrone.AIR);
        }
    }

    public void atterrir(){
        if (robotVolant.getMode() == EModeDrone.AIR && robotVolant.getCaseFinale().getZ() == 0){
            robotVolant.setEtat(EModeDrone.GROUND);
        }
    }
}
