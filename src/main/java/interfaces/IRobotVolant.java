package interfaces;

import enumerations.EDirectionAerien;
import enumerations.EModeDrone;
import modele.Case3D;
import modele.EspaceVol;
import strategie.StrategieDeplacementAerien;

/** Interface permettant de piloter le robot sans connaître son type concret. */
public interface IRobotVolant {
    EDirectionAerien getSens();
    void setSens(EDirectionAerien sens);
    EModeDrone getMode();
    void setEtat(EModeDrone etat);
    Case3D getCaseDepart();
    Case3D getCaseFinale();
    void setCaseFinale(Case3D caseFinale);
    EspaceVol getEspaceVol();
    StrategieDeplacementAerien getStrategieDeplacementAerien();
}
