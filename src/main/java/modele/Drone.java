package modele;

import enumerations.EDirection;
import interfaces.IRobotVolant;
import strategie.DeplacementAerien;
import strategie.StrategieDeplacementAerien;

public class Drone implements IRobotVolant {
    private EspaceVol air;
    private Case3D caseDepart;
    private Case3D caseFinale;
    private EDirection sens;
    private StrategieDeplacementAerien strategieDeplacementAerien;

    public Drone(int lignes, int colonnes, int hauteur, int posX, int posY, int posZ,
                    EDirection sens) {
        this.air = new EspaceVol(lignes, colonnes, hauteur);
        this.caseDepart = air.getCase(posX, posY, posZ);
        this.caseFinale = caseDepart;
        this.strategieDeplacementAerien = new DeplacementAerien();
        setSens(sens);
    }

    @Override
    public StrategieDeplacementAerien getStrategieDeplacementAerien() {
        return strategieDeplacementAerien;
    }

    @Override public Case3D getCaseFinale() { return caseFinale; }
    @Override public EDirection getSens() { return sens; }
    @Override public void setSens(EDirection sens) { this.sens = sens; }
    @Override public void setCaseFinale(Case3D caseFinale) { this.caseFinale = caseFinale; }
    @Override public EspaceVol getEspaceVol() { return air; }
    public void setAir(EspaceVol air) { this.air = air; }
    public Case3D getCaseDepart() { return caseDepart; }

    @Override
    public String toString() {
        return "Ma position finale est X = " + caseFinale.getX()
                + ", Y = " + caseFinale.getY()
                + ", Z = " + caseFinale.getZ()
                + " et je suis orientée : " + sens;
    }
}
