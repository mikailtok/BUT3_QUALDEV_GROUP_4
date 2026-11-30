package start;

import dao.LecteurPlanDeVol;
import exceptions.DeplacementException;
import modele.PlanDeVol;
import service.RobotVolantManager;

import java.io.IOException;
import java.nio.file.Path;

/** Pilote un drone à partir d'un fichier de plan de vol (par défaut : drone.txt). */
public class DemarreDroneFichier {

    private static final String FICHIER_PAR_DEFAUT = "src/main/resources/drone.txt";

    public static void main(String[] args) throws IOException {
        Path fichier = Path.of(args.length > 0 ? args[0] : FICHIER_PAR_DEFAUT);
        PlanDeVol plan;
        try {
            plan = new LecteurPlanDeVol().lire(fichier);
        } catch (IllegalArgumentException e) {
            System.out.println("Fichier invalide : " + e.getMessage());
            return;
        }
        try {
            new RobotVolantManager(plan.drone()).executer(plan.instructions());
            System.out.println("Plan de vol terminé : " + plan.drone());
        } catch (DeplacementException e) {
            System.out.println("Plan de vol interrompu (" + e.getMessage() + ") : " + plan.drone());
        }
    }
}
