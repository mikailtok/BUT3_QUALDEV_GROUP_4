package dao;

import enumerations.EModeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.PlanDeVol;
import org.junit.Test;
import service.RobotVolantManager;

import java.util.List;

import static enumerations.EDirectionAerien.*;
import static org.junit.Assert.*;

public class TestLecteurPlanDeVol {

    private final LecteurPlanDeVol lecteur = new LecteurPlanDeVol();

    @Test
    public void testLectureDuDroneEtDesInstructions() {
        PlanDeVol plan = lecteur.parser(List.of(
                "# espace de vol", "5 5 3", "", "2 2 0 n", "DECOLLER", "DAH S", "ALLER 4 4 3", "RETOUR"));
        Drone drone = plan.drone();
        assertPosition(drone, 2, 2, 0);
        assertEquals(NORTH, drone.getSens());
        assertEquals(EModeDrone.GROUND, drone.getMode());
        assertEquals(6 * 6 * 4, drone.getEspaceVol().getTaille());
        assertEquals(4, plan.instructions().size());
    }

    @Test
    public void testInstructionsPilotentLeDrone() throws DeplacementException {
        PlanDeVol plan = lecteur.parser(List.of("5 5 3", "2 2 0 N", "DECOLLER", "DAH s", "ALLER 4 4 3"));
        new RobotVolantManager(plan.drone()).executer(plan.instructions());
        assertPosition(plan.drone(), 4, 4, 3);
    }

    @Test
    public void testAtterrissageEtRetour() throws DeplacementException {
        PlanDeVol plan = lecteur.parser(List.of("5 5 3", "1 1 0 E", "decoller", "ALLER 3 3 2", "RETOUR"));
        new RobotVolantManager(plan.drone()).executer(plan.instructions());
        assertPosition(plan.drone(), 1, 1, 0);
        assertEquals(EModeDrone.GROUND, plan.drone().getMode());
    }

    @Test
    public void testExecutionArreteeAuPremierDeplacementImpossible() {
        PlanDeVol plan = lecteur.parser(List.of("5 5 3", "2 1 0 N", "DECOLLER", "A", "A", "H"));
        RobotVolantManager manager = new RobotVolantManager(plan.drone());
        assertThrows(DeplacementException.class, () -> manager.executer(plan.instructions()));
        assertPosition(plan.drone(), 2, 0, 1);
    }

    @Test
    public void testInstructionAuSolRefusee() {
        PlanDeVol plan = lecteur.parser(List.of("5 5 3", "2 2 0 N", "A"));
        RobotVolantManager manager = new RobotVolantManager(plan.drone());
        assertThrows(DeplacementException.class, () -> manager.executer(plan.instructions()));
        assertPosition(plan.drone(), 2, 2, 0);
    }

    @Test
    public void testFichierIncomplet() {
        assertErreur(List.of(), "espace de vol");
        assertErreur(List.of("# rien", "5 5 3"), "espace de vol");
    }

    @Test
    public void testLignesInvalides() {
        assertErreur(List.of("5 5", "2 2 0 N"), "Ligne 1");
        assertErreur(List.of("5 cinq 3", "2 2 0 N"), "Ligne 1");
        assertErreur(List.of("5 5 -1", "2 2 0 N"), "Ligne 1");
        assertErreur(List.of("5 5 3", "2 2 0 X"), "Ligne 2");
        assertErreur(List.of("5 5 3", "9 2 0 N"), "Ligne 2");
        assertErreur(List.of("5 5 3", "2 2 0 N", "DECOLLER", "VOLER"), "Ligne 4");
        assertErreur(List.of("5 5 3", "2 2 0 N", "ALLER 1 2"), "Ligne 3");
        assertErreur(List.of("5 5 3", "2 2 0 N", "DECOLLER maintenant"), "Ligne 3");
    }

    private void assertErreur(List<String> contenu, String attendu) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> lecteur.parser(contenu));
        assertTrue(e.getMessage(), e.getMessage().contains(attendu));
    }

    private static void assertPosition(Drone drone, int x, int y, int z) {
        assertEquals(x, drone.getCaseFinale().getX());
        assertEquals(y, drone.getCaseFinale().getY());
        assertEquals(z, drone.getCaseFinale().getZ());
    }
}
