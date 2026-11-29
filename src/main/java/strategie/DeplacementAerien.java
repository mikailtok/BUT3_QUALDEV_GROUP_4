package strategie;

import enumerations.EDeplacementAerien;
import enumerations.EDirectionAerien;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import enumerations.EModeDrone;

/** Déplacement historique : avancer d'une case, pivoter de 90 degrés. */
public class DeplacementAerien implements StrategieDeplacementAerien {

    @Override
    public void deplacer(IRobotVolant robotVolant, EDeplacementAerien commande) throws DeplacementException {
        if (robotVolant == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        if (robotVolant.getMode() == EModeDrone.AIR) {
            switch (commande) {
                case A:
                    avancer(robotVolant, nombreCasesParAvance());
                    break;
                case D:
                    tourner(robotVolant, 1);
                    break;
                case G:
                    tourner(robotVolant, -1);
                    break;
                case H:
                    gererHauteur(robotVolant, nombreCasesParAvance());
                    break;
                case B:
                    gererHauteur(robotVolant, -nombreCasesParAvance());
                    break;
                default:
                    throw new IllegalArgumentException("Commande inconnue : " + commande);
            }
        }
    }

    protected int nombreCasesParAvance() {
        return 1;
    }

    private void tourner(IRobotVolant robotVolant, int sensRotation) {
        // Ordre horaire : N, NE, E, SE, S, SW, W, NW.
        EDirectionAerien[] directions = {EDirectionAerien.NORTH, EDirectionAerien.NORTHEAST, EDirectionAerien.EAST,
                EDirectionAerien.SOUTHEAST, EDirectionAerien.SOUTH, EDirectionAerien.SOUTHWEST, EDirectionAerien.WEST,
                EDirectionAerien.NORTHWEST};
        int index = -1;
        for (int i = 0; i < directions.length; i++) {
            if (directions[i] == robotVolant.getSens()) {
                index = i;
                break;
            }
        }
        if (index < 0) {
            throw new IllegalArgumentException("Orientation du robot invalide");
        }
        robotVolant.setSens(directions[(index + sensRotation + directions.length) % directions.length]);
    }

    private void gererHauteur(IRobotVolant robotVolant, int distance) throws DeplacementException {
        int x = robotVolant.getCaseFinale().getX();
        int y = robotVolant.getCaseFinale().getY();
        int z = robotVolant.getCaseFinale().getZ();
        z += distance;
        try {
            // Si la destination est hors grille, la position reste inchangée.
            robotVolant.setCaseFinale(robotVolant.getEspaceVol().getCase(x, y, z));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }

    private void avancer(IRobotVolant robotVolant, int distance) throws DeplacementException {
        int x = robotVolant.getCaseFinale().getX();
        int y = robotVolant.getCaseFinale().getY();
        int z = robotVolant.getCaseFinale().getZ();
        if (robotVolant.getSens() == null) {
            throw new IllegalArgumentException("Orientation du robot absente");
        }
        switch (robotVolant.getSens()) {
            case NORTH: y -= distance; break;
            case NORTHEAST: y -= distance; x += distance; break;
            case NORTHWEST: y -= distance; x -= distance; break;
            case EAST:  x += distance; break;
            case WEST:  x -= distance; break;
            case SOUTH: y += distance; break;
            case SOUTHEAST: y += distance; x += distance; break;
            case SOUTHWEST: y += distance; x -= distance; break;
            default: throw new IllegalArgumentException("Orientation inconnue");
        }
        try {
            // Si la destination est hors grille, la position reste inchangée.
            robotVolant.setCaseFinale(robotVolant.getEspaceVol().getCase(x, y, z));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }


}
