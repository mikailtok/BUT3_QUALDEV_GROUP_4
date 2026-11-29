package modele;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TestEspaceVol {

    private EspaceVol espaceVol;

    @Before
    public void setUp() {
        // Création d'une grille de 6 * 6 * 6 = 216 cases
        this.espaceVol = new EspaceVol(5,5, 5);
    }

    @Test
    public void testVerifierNombreCases() {
        System.out.println("testVerifierNombreCases");
        // l'objectif est de véifier que la grille contient bien le nombre de cases désiré.
        Assert.assertEquals(216, espaceVol.getTaille());
    }

}
