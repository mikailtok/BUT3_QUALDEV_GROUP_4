package start;

import exceptions.DeplacementException;
import modele.Drone;
import service.RobotVolantManager;

import static enumerations.EDeplacementAerien.A;
import static enumerations.EDeplacementAerien.D;
import static enumerations.EDirection.NORTH;

public class DemarreDrone {
    public static void main(String[] args) throws DeplacementException {
        Drone drone = new Drone(5, 5, 5, 2,2, 0, NORTH);
        RobotVolantManager managerVolant = new RobotVolantManager(drone);

        managerVolant.deplacement(D);
        managerVolant.deplacement(A);
        System.out.println("drone : " + drone);
    }
}
