package interfaces;

import exceptions.DeplacementException;
import service.RobotVolantManager;

/** Une instruction d'un plan de vol, exécutée par le manager du drone. */
@FunctionalInterface
public interface IInstructionVol {
    void executer(RobotVolantManager manager) throws DeplacementException;
}
