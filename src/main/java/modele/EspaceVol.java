package modele;

import java.util.ArrayList;
import java.util.List;

public class EspaceVol {
    // Un espace de vol contient un ensemble de cases 3D.
    private List<Case3D> cases;

    // Un tableau de 5 x 5 x 5 contient 216 éléments.
    public int getTaille( ) {
        return cases.size();
    }

    /*
     * @return : La case de coordonnées x, y, z.
     */
    public Case3D getCase(int x, int y, int z) {
        int maxX = cases.get(cases.size() - 1).getX();
        int maxY = cases.get(cases.size() - 1).getY();
        int maxZ = cases.get(cases.size() - 1).getZ();
        if (x < 0 || y < 0 || z < 0 || x > maxX || y > maxY || z > maxZ) {
            throw new IndexOutOfBoundsException("Case hors de la grille : (" + x + ", " + y + ", " + z + ")");
        }
        return this.cases.get(x * (maxY + 1) * (maxZ + 1) + y * (maxZ + 1) + z);
    }

    public EspaceVol(int lignes, int colonnes, int hauteur) {
        initEspaceVol(lignes, colonnes, hauteur);
    }

    /*
     * Initialisation de l'espace de vol' ...
     */
    private void initEspaceVol(int lignes, int colonnes, int hauteur) {
        cases = new ArrayList<>();
        for (int x = 0; x <= lignes; x++) {
            for (int y = 0; y <= colonnes; y++) {
                for (int z = 0; z <= hauteur; z++) {
                    Case3D element = new Case3D(x, y, z);
                    cases.add(element);
                }
            }
        }
    }
}
