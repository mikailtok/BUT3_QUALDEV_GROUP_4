package strategie;

import enumerations.EDeplacementAerien;
import enumerations.EDirectionAerien;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Case3D;
import enumerations.EModeDrone;

/** Déplacement historique : avancer d'une case, pivoter de 90 degrés. */
public class DeplacementAerien implements StrategieDeplacementAerien {

    @Override
    public void deplacer(IRobotVolant robotVolant, EDeplacementAerien commande) throws DeplacementException {
        if (robotVolant == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        verifierEnVol(robotVolant);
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
            case S:
                // Vol stationnaire : le drone garde sa position.
                break;
            default:
                throw new IllegalArgumentException("Commande inconnue : " + commande);
        }
    }

    /** Règle d'abord l'altitude, puis se déplace dans le plan (en diagonale si X et Y changent). */
    @Override
    public void allerA(IRobotVolant robotVolant, Case3D cible) throws DeplacementException {
        if (robotVolant == null || cible == null) {
            throw new IllegalArgumentException("Le robot et la cible sont obligatoires");
        }
        verifierEnVol(robotVolant);
        try {
            robotVolant.getEspaceVol().getCase(cible.getX(), cible.getY(), cible.getZ());
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Cible hors de l'espace de vol : ("
                    + cible.getX() + ", " + cible.getY() + ", " + cible.getZ() + ")");
        }
        while (robotVolant.getCaseFinale().getZ() != cible.getZ()) {
            gererHauteur(robotVolant, Integer.signum(cible.getZ() - robotVolant.getCaseFinale().getZ()));
        }
        while (robotVolant.getCaseFinale().getX() != cible.getX()
                || robotVolant.getCaseFinale().getY() != cible.getY()) {
            int dx = Integer.signum(cible.getX() - robotVolant.getCaseFinale().getX());
            int dy = Integer.signum(cible.getY() - robotVolant.getCaseFinale().getY());
            robotVolant.setSens(EDirectionAerien.depuis(dx, dy));
            avancer(robotVolant, 1);
        }
    }

    private void verifierEnVol(IRobotVolant robotVolant) throws DeplacementException {
        if (robotVolant.getMode() != EModeDrone.AIR) {
            throw new DeplacementException("Le drone doit être en vol");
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
        x += robotVolant.getSens().getDx() * distance;
        y += robotVolant.getSens().getDy() * distance;
        try {
            // Si la destination est hors grille, la position reste inchangée.
            robotVolant.setCaseFinale(robotVolant.getEspaceVol().getCase(x, y, z));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }


}
