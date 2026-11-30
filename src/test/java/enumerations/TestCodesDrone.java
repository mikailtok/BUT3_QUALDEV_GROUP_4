package enumerations;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestCodesDrone {

    @Test
    public void testOrientationDepuisCode() {
        assertEquals(EDirectionAerien.NORTH, EDirectionAerien.fromCode("N"));
        assertEquals(EDirectionAerien.SOUTHWEST, EDirectionAerien.fromCode("SW"));
        for (EDirectionAerien sens : EDirectionAerien.values()) {
            assertEquals(sens, EDirectionAerien.fromCode(sens.getCode()));
        }
    }

    @Test
    public void testCommandeDepuisLettre() {
        assertEquals(EDeplacementAerien.H, EDeplacementAerien.fromCode('H'));
        for (EDeplacementAerien commande : EDeplacementAerien.values()) {
            assertEquals(commande, EDeplacementAerien.fromCode(commande.name().charAt(0)));
        }
    }

    @Test
    public void testCodesInconnus() {
        assertThrows(IllegalArgumentException.class, () -> EDirectionAerien.fromCode("X"));
        assertThrows(IllegalArgumentException.class, () -> EDeplacementAerien.fromCode('Z'));
    }
}
