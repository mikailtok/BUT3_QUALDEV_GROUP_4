package start;

import exceptions.DeplacementException;
import modele.Drone;
import service.RobotVolantManager;

import static enumerations.EDeplacementAerien.*;
import static enumerations.EDirectionAerien.NORTH;

public class DemarreDrone {
    public static void main(String[] args) throws DeplacementException {
        Drone drone = new Drone(5, 5, 5, 2,2, 0, NORTH);
        RobotVolantManager managerVolant = new RobotVolantManager(drone);

        managerVolant.decollage();
        managerVolant.deplacement(D);
        managerVolant.deplacement(A);
        managerVolant.deplacement(H);
        managerVolant.deplacement(H);
        managerVolant.deplacement(B);
        managerVolant.deplacement(B);
        managerVolant.atterrir();
        managerVolant.deplacement(A);
        managerVolant.deplacement(H);
        managerVolant.deplacement(D);
        System.out.println("drone : " + drone);
    }
}
