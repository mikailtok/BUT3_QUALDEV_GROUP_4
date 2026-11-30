package start;

import exceptions.DeplacementException;
import modele.Drone;
import service.RobotVolantManager;

import static enumerations.EDeplacementAerien.*;
import static enumerations.EDirectionAerien.NORTH;

public class DemarreDrone {
    public static void main(String[] args) throws DeplacementException {
        Drone drone = new Drone(5, 5, 5, 2, 2, 0, NORTH);
        RobotVolantManager managerVolant = new RobotVolantManager(drone);

        managerVolant.decollage();
        managerVolant.deplacement(D);
        managerVolant.deplacement(A);
        managerVolant.deplacement(H);
        managerVolant.deplacement(S);
        System.out.println("Commandes      : " + drone);

        managerVolant.allerA(5, 5, 4);
        System.out.println("Coordonnées    : " + drone);

        managerVolant.retourDepart();
        System.out.println("Retour départ  : " + drone);
    }
}
