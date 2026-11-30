package dao;

import enumerations.EModeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.PlanDeVol;
import org.junit.Test;
import service.RobotVolantManager;

import java.io.IOException;
import java.nio.file.Path;

import static enumerations.EDirectionAerien.SOUTHEAST;
import static org.junit.Assert.*;

/** Vérifie les plans de vol d'exemple de src/test/resources/plans. */
public class TestPlansExemples {

    private final LecteurPlanDeVol lecteur = new LecteurPlanDeVol();

    @Test
    public void testDiagonales() throws IOException, DeplacementException {
        PlanDeVol plan = lire("diagonales.txt");
        new RobotVolantManager(plan.drone()).executer(plan.instructions());
        assertPosition(plan.drone(), 3, 3, 0);
        assertEquals(SOUTHEAST, plan.drone().getSens());
        assertEquals(EModeDrone.GROUND, plan.drone().getMode());
    }

    @Test
    public void testHorsLimites() throws IOException {
        PlanDeVol plan = lire("hors-limites.txt");
        RobotVolantManager manager = new RobotVolantManager(plan.drone());
        assertThrows(DeplacementException.class, () -> manager.executer(plan.instructions()));
        assertPosition(plan.drone(), 1, 1, 2);
        assertEquals(EModeDrone.AIR, plan.drone().getMode());
    }

    @Test
    public void testInvalide() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> lire("invalide.txt"));
        assertTrue(e.getMessage(), e.getMessage().startsWith("Ligne 5"));
    }

    private PlanDeVol lire(String nom) throws IOException {
        return lecteur.lire(Path.of("src/test/resources/plans", nom));
    }

    private static void assertPosition(Drone drone, int x, int y, int z) {
        assertEquals(x, drone.getCaseFinale().getX());
        assertEquals(y, drone.getCaseFinale().getY());
        assertEquals(z, drone.getCaseFinale().getZ());
    }
}
