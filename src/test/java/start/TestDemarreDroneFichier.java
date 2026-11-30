package start;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

import static org.junit.Assert.assertTrue;

/** Vérifie le pilotage du drone de bout en bout à partir d'un fichier. */
public class TestDemarreDroneFichier {

    @Rule
    public TemporaryFolder dossier = new TemporaryFolder();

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
    public void testFichierParDefautRevientAuDepart() throws Exception {
        DemarreDroneFichier.main(new String[0]);
        String texte = texte();
        assertTrue(texte, texte.startsWith("Plan de vol terminé"));
        assertTrue(texte, texte.contains("X = 2, Y = 2, Z = 0"));
    }

    @Test
    public void testPlanInterrompuParUnDeplacementImpossible() throws Exception {
        File fichier = dossier.newFile("bloque.txt");
        Files.write(fichier.toPath(), List.of("3 3 2", "0 0 0 N", "DECOLLER", "A"));
        DemarreDroneFichier.main(new String[]{fichier.getPath()});
        String texte = texte();
        assertTrue(texte, texte.startsWith("Plan de vol interrompu"));
        assertTrue(texte, texte.contains("X = 0, Y = 0, Z = 1"));
    }

    @Test
    public void testFichierInvalideIndiqueLaLigne() throws Exception {
        File fichier = dossier.newFile("invalide.txt");
        Files.write(fichier.toPath(), List.of("5 5 3", "2 2 0 N", "DECOLLER", "VOLER"));
        DemarreDroneFichier.main(new String[]{fichier.getPath()});
        assertTrue(texte(), texte().startsWith("Fichier invalide : Ligne 4"));
    }

    private String texte() {
        return sortie.toString(StandardCharsets.UTF_8);
    }
}
