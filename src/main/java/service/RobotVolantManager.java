package service;

import enumerations.EDeplacementAerien;
import enumerations.EModeDrone;
import exceptions.DeplacementException;
import interfaces.IInstructionVol;
import interfaces.IRobotVolant;
import modele.Case3D;

import java.util.List;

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

    /** Exécute les instructions dans l'ordre ; s'arrête à la première impossible. */
    public void executer(List<IInstructionVol> instructions) throws DeplacementException {
        for (IInstructionVol instruction : instructions) {
            instruction.executer(this);
        }
    }

    public void allerA(int x, int y, int z) throws DeplacementException {
        robotVolant.getStrategieDeplacementAerien().allerA(robotVolant, new Case3D(x, y, z));
    }

    /** Rejoint la verticale du point de départ à l'altitude courante, puis atterrit. */
    public void retourDepart() throws DeplacementException {
        Case3D depart = robotVolant.getCaseDepart();
        allerA(depart.getX(), depart.getY(), robotVolant.getCaseFinale().getZ());
        atterrir();
    }

    /** Le drone passe en vol et monte d'une case pour quitter le sol. */
    public void decollage() throws DeplacementException {
        if (robotVolant.getMode() == EModeDrone.AIR) {
            throw new DeplacementException("Le drone est déjà en vol");
        }
        robotVolant.setEtat(EModeDrone.AIR);
        try {
            deplacement(EDeplacementAerien.H);
        } catch (DeplacementException e) {
            robotVolant.setEtat(EModeDrone.GROUND);
            throw e;
        }
    }

    /** Descente verticale jusqu'au sol (z = 0). */
    public void atterrir() throws DeplacementException {
        if (robotVolant.getMode() == EModeDrone.GROUND) {
            throw new DeplacementException("Le drone est déjà au sol");
        }
        Case3D position = robotVolant.getCaseFinale();
        robotVolant.setCaseFinale(robotVolant.getEspaceVol().getCase(position.getX(), position.getY(), 0));
        robotVolant.setEtat(EModeDrone.GROUND);
    }
}
