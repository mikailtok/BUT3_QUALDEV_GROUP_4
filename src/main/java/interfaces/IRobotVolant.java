package interfaces;

import enumerations.EDirection;
import modele.Case3D;
import modele.EspaceVol;
import strategie.StrategieDeplacementAerien;

/** Interface permettant de piloter le robot sans connaître son type concret. */
public interface IRobotVolant {
    EDirection getSens();
    void setSens(EDirection sens);
    Case3D getCaseFinale();
    void setCaseFinale(Case3D caseFinale);
    EspaceVol getEspaceVol();
    StrategieDeplacementAerien getStrategieDeplacementAerien();
}
