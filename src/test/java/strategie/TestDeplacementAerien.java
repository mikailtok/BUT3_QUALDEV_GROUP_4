package strategie;

import enumerations.EDirectionAerien;
import exceptions.DeplacementException;
import modele.Drone;
import org.junit.Before;
import org.junit.Test;
import service.RobotVolantManager;

import static enumerations.EDeplacementAerien.*;
import static enumerations.EDirectionAerien.*;
import static org.junit.Assert.*;

public class TestDeplacementAerien {

    private Drone drone;
    private RobotVolantManager manager;

    @Before
    public void setUp() throws DeplacementException {
        // Espace de (0,0,0) à (5,5,3) ; après décollage le drone est en (2,2,1).
        drone = new Drone(5, 5, 3, 2, 2, 0, NORTH);
        manager = new RobotVolantManager(drone);
        manager.decollage();
    }

    @Test
    public void testAvancerVersLeNord() throws DeplacementException {
        manager.deplacement(A);
        assertPosition(2, 1, 1);
    }

    @Test
    public void testRotationDe45Degres() throws DeplacementException {
        manager.deplacement(D);
        assertEquals(NORTHEAST, drone.getSens());
        manager.deplacement(G);
        manager.deplacement(G);
        assertEquals(NORTHWEST, drone.getSens());
        assertPosition(2, 2, 1);
    }

    @Test
    public void testHuitRotationsRamenentAuNord() throws DeplacementException {
        for (int i = 0; i < 8; i++) {
            manager.deplacement(D);
        }
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testDeplacementsDiagonaux() throws DeplacementException {
        manager.deplacement(D);           // NE
        manager.deplacement(A);
        assertPosition(3, 1, 1);
        manager.deplacement(D);
        manager.deplacement(D);           // SE
        manager.deplacement(A);
        assertPosition(4, 2, 1);
    }

    @Test
    public void testChaqueOrientationAvanceDUneCase() {
        for (EDirectionAerien sens : EDirectionAerien.values()) {
            assertEquals(sens, EDirectionAerien.depuis(sens.getDx(), sens.getDy()));
            assertTrue(Math.abs(sens.getDx()) <= 1 && Math.abs(sens.getDy()) <= 1);
        }
        assertThrows(IllegalArgumentException.class, () -> EDirectionAerien.depuis(0, 0));
    }

    @Test
    public void testMonterEtDescendre() throws DeplacementException {
        manager.deplacement(H);
        manager.deplacement(H);
        assertPosition(2, 2, 3);
        manager.deplacement(B);
        assertPosition(2, 2, 2);
    }

    @Test
    public void testPlafondNeModifiePasPosition() throws DeplacementException {
        manager.deplacement(H);
        manager.deplacement(H);
        assertThrows(DeplacementException.class, () -> manager.deplacement(H));
        assertPosition(2, 2, 3);
    }

    @Test
    public void testSortieHorizontaleNeModifiePasPosition() throws DeplacementException {
        manager.deplacement(A);
        manager.deplacement(A);
        assertThrows(DeplacementException.class, () -> manager.deplacement(A));
        assertPosition(2, 0, 1);
    }

    @Test
    public void testVolStationnaire() throws DeplacementException {
        manager.deplacement(S);
        assertPosition(2, 2, 1);
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testVolStationnaireAuSolInterdit() throws DeplacementException {
        manager.atterrir();
        assertThrows(DeplacementException.class, () -> manager.deplacement(S));
    }

    @Test
    public void testCommandeObligatoire() {
        assertThrows(IllegalArgumentException.class, () -> manager.deplacement(null));
    }

    private void assertPosition(int x, int y, int z) {
        assertEquals(x, drone.getCaseFinale().getX());
        assertEquals(y, drone.getCaseFinale().getY());
        assertEquals(z, drone.getCaseFinale().getZ());
    }
}
