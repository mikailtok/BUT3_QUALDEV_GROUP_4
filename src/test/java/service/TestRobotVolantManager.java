package service;

import enumerations.EModeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import org.junit.Before;
import org.junit.Test;

import static enumerations.EDeplacementAerien.*;
import static enumerations.EDirectionAerien.*;
import static org.junit.Assert.*;

public class TestRobotVolantManager {

    private Drone drone;
    private RobotVolantManager manager;

    @Before
    public void setUp() {
        // Espace de vol de (0,0,0) à (5,5,3), départ au sol en (2,2,0).
        drone = new Drone(5, 5, 3, 2, 2, 0, NORTH);
        manager = new RobotVolantManager(drone);
    }

    @Test
    public void testDecollageQuitteLeSol() throws DeplacementException {
        manager.decollage();
        assertEquals(EModeDrone.AIR, drone.getMode());
        assertPosition(2, 2, 1);
    }

    @Test
    public void testDoubleDecollageInterdit() throws DeplacementException {
        manager.decollage();
        assertThrows(DeplacementException.class, manager::decollage);
    }

    @Test
    public void testDecollageSansHauteurInterdit() {
        Drone basPlafond = new Drone(5, 5, 0, 2, 2, 0, NORTH);
        RobotVolantManager managerBas = new RobotVolantManager(basPlafond);
        assertThrows(DeplacementException.class, managerBas::decollage);
        assertEquals(EModeDrone.GROUND, basPlafond.getMode());
    }

    @Test
    public void testAtterrissageDescendJusquAuSol() throws DeplacementException {
        manager.decollage();
        manager.deplacement(H);
        manager.deplacement(H);
        manager.atterrir();
        assertEquals(EModeDrone.GROUND, drone.getMode());
        assertPosition(2, 2, 0);
    }

    @Test
    public void testAtterrissageAuSolInterdit() {
        assertThrows(DeplacementException.class, manager::atterrir);
    }

    @Test
    public void testCommandeAuSolInterdite() {
        assertThrows(DeplacementException.class, () -> manager.deplacement(A));
        assertPosition(2, 2, 0);
    }

    @Test
    public void testAllerAAvecDiagonales() throws DeplacementException {
        manager.decollage();
        manager.allerA(4, 0, 3);          // deux pas en diagonale nord-est
        assertPosition(4, 0, 3);
        assertEquals(NORTHEAST, drone.getSens());
        manager.allerA(5, 0, 3);          // puis un pas vers l'est
        assertEquals(EAST, drone.getSens());
    }

    @Test
    public void testAllerALigneDroite() throws DeplacementException {
        manager.decollage();
        manager.allerA(0, 2, 1);
        assertPosition(0, 2, 1);
        assertEquals(WEST, drone.getSens());
    }

    @Test
    public void testAllerASurPlace() throws DeplacementException {
        manager.decollage();
        manager.allerA(2, 2, 1);
        assertPosition(2, 2, 1);
    }

    @Test
    public void testCibleHorsLimitesNeDeplacePas() throws DeplacementException {
        manager.decollage();
        assertThrows(DeplacementException.class, () -> manager.allerA(6, 2, 1));
        assertThrows(DeplacementException.class, () -> manager.allerA(2, -1, 1));
        assertThrows(DeplacementException.class, () -> manager.allerA(2, 2, 4));
        assertPosition(2, 2, 1);
    }

    @Test
    public void testAllerAAuSolInterdit() {
        assertThrows(DeplacementException.class, () -> manager.allerA(3, 3, 1));
        assertPosition(2, 2, 0);
    }

    @Test
    public void testRetourDepart() throws DeplacementException {
        manager.decollage();
        manager.allerA(5, 4, 3);
        manager.retourDepart();
        assertPosition(2, 2, 0);
        assertEquals(EModeDrone.GROUND, drone.getMode());
    }

    @Test
    public void testRetourDepartAuSolInterdit() {
        assertThrows(DeplacementException.class, manager::retourDepart);
    }

    @Test
    public void testRobotObligatoire() {
        assertThrows(IllegalArgumentException.class, () -> new RobotVolantManager(null));
    }

    private void assertPosition(int x, int y, int z) {
        assertEquals(x, drone.getCaseFinale().getX());
        assertEquals(y, drone.getCaseFinale().getY());
        assertEquals(z, drone.getCaseFinale().getZ());
    }
}
