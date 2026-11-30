package modele;

import enumerations.EDirectionAerien;
import enumerations.EModeDrone;
import interfaces.IRobotVolant;
import strategie.DeplacementAerien;
import strategie.StrategieDeplacementAerien;

public class Drone implements IRobotVolant {
    private EspaceVol air;
    private Case3D caseDepart;
    private Case3D caseFinale;
    private EDirectionAerien sens;
    private StrategieDeplacementAerien strategieDeplacementAerien;
    private EModeDrone etat;

    public Drone(int lignes, int colonnes, int hauteur, int posX, int posY, int posZ,
                    EDirectionAerien sens) {
        this.air = new EspaceVol(lignes, colonnes, hauteur);
        this.caseDepart = air.getCase(posX, posY, posZ);
        this.caseFinale = caseDepart;
        this.strategieDeplacementAerien = new DeplacementAerien();
        this.etat = EModeDrone.GROUND;
        setSens(sens);
    }

    @Override
    public StrategieDeplacementAerien getStrategieDeplacementAerien() {
        return strategieDeplacementAerien;
    }

    @Override public Case3D getCaseFinale() { return caseFinale; }
    @Override public EDirectionAerien getSens() { return sens; }
    @Override public void setSens(EDirectionAerien sens) { this.sens = sens; }
    @Override public EModeDrone getMode() { return etat; }
    @Override public void setEtat(EModeDrone etat) { this.etat = etat; }
    @Override public void setCaseFinale(Case3D caseFinale) { this.caseFinale = caseFinale; }
    @Override public EspaceVol getEspaceVol() { return air; }
    public void setAir(EspaceVol air) { this.air = air; }
    @Override public Case3D getCaseDepart() { return caseDepart; }

    @Override
    public String toString() {
        return "Ma position finale est X = " + caseFinale.getX()
                + ", Y = " + caseFinale.getY()
                + ", Z = " + caseFinale.getZ()
                + " je suis orientée : " + sens
                + " et je suis placé : " + etat;
    }
}
