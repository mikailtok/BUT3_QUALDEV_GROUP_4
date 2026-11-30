package start;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertTrue;

/** Vérifie que la démonstration du drone s'exécute de bout en bout. */
public class TestDemarreDrone {

    private final ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    private PrintStream sortieOrigine;

    @Before
    public void capturer() {
        sortieOrigine = System.out;
        System.setOut(new PrintStream(sortie, true, StandardCharsets.UTF_8));
    }

    @After
    public void restaurer() {
        System.setOut(sortieOrigine);
    }

    @Test
    public void testDemonstrationRevientAuDepart() throws Exception {
        DemarreDrone.main(new String[0]);
        String texte = sortie.toString(StandardCharsets.UTF_8);
        assertTrue(texte.contains("X = 5, Y = 5, Z = 4"));
        assertTrue(texte.contains("X = 2, Y = 2, Z = 0"));
    }
}
