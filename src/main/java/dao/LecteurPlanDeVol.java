package dao;

import enumerations.EDeplacementAerien;
import enumerations.EDirectionAerien;
import interfaces.IInstructionVol;
import modele.Drone;
import modele.PlanDeVol;
import service.RobotVolantManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lit un plan de vol :
 * ligne 1 : xMax yMax zMax ; ligne 2 : x y z orientation ;
 * puis une instruction par ligne : DECOLLER, ATTERRIR, RETOUR, ALLER x y z,
 * ou une suite de commandes A G D H B S.
 * Les lignes vides et celles qui commencent par # sont ignorées.
 */
public class LecteurPlanDeVol {

    private record Ligne(int numero, List<String> mots) {
    }

    public PlanDeVol lire(Path fichier) throws IOException {
        return parser(Files.readAllLines(fichier));
    }

    public PlanDeVol parser(List<String> contenu) {
        List<Ligne> lignes = new ArrayList<>();
        for (int i = 0; i < contenu.size(); i++) {
            String texte = contenu.get(i).strip();
            if (!texte.isEmpty() && !texte.startsWith("#")) {
                lignes.add(new Ligne(i + 1, List.of(texte.split("\\s+"))));
            }
        }
        if (lignes.size() < 2) {
            throw new IllegalArgumentException("Le fichier doit contenir l'espace de vol et la position de départ");
        }
        Drone drone = creerDrone(lignes.get(0), lignes.get(1));
        List<IInstructionVol> instructions = new ArrayList<>();
        for (Ligne ligne : lignes.subList(2, lignes.size())) {
            instructions.add(instruction(ligne));
        }
        return new PlanDeVol(drone, instructions);
    }

    private Drone creerDrone(Ligne espace, Ligne depart) {
        verifierNombreDeMots(espace, 3);
        verifierNombreDeMots(depart, 4);
        int xMax = entier(espace, 0);
        int yMax = entier(espace, 1);
        int zMax = entier(espace, 2);
        if (xMax < 0 || yMax < 0 || zMax < 0) {
            throw erreur(espace, "les dimensions de l'espace de vol doivent être positives");
        }
        EDirectionAerien sens;
        try {
            sens = EDirectionAerien.fromCode(depart.mots().get(3).toUpperCase());
        } catch (IllegalArgumentException e) {
            throw erreur(depart, e.getMessage());
        }
        try {
            return new Drone(xMax, yMax, zMax, entier(depart, 0), entier(depart, 1), entier(depart, 2), sens);
        } catch (IndexOutOfBoundsException e) {
            throw erreur(depart, "position de départ hors de l'espace de vol");
        }
    }

    private IInstructionVol instruction(Ligne ligne) {
        switch (ligne.mots().get(0).toUpperCase()) {
            case "DECOLLER":
                verifierNombreDeMots(ligne, 1);
                return RobotVolantManager::decollage;
            case "ATTERRIR":
                verifierNombreDeMots(ligne, 1);
                return RobotVolantManager::atterrir;
            case "RETOUR":
                verifierNombreDeMots(ligne, 1);
                return RobotVolantManager::retourDepart;
            case "ALLER":
                verifierNombreDeMots(ligne, 4);
                int x = entier(ligne, 1);
                int y = entier(ligne, 2);
                int z = entier(ligne, 3);
                return manager -> manager.allerA(x, y, z);
            default:
                List<EDeplacementAerien> commandes = commandes(ligne);
                return manager -> {
                    for (EDeplacementAerien commande : commandes) {
                        manager.deplacement(commande);
                    }
                };
        }
    }

    private List<EDeplacementAerien> commandes(Ligne ligne) {
        List<EDeplacementAerien> commandes = new ArrayList<>();
        for (char lettre : String.join("", ligne.mots()).toUpperCase().toCharArray()) {
            try {
                commandes.add(EDeplacementAerien.fromCode(lettre));
            } catch (IllegalArgumentException e) {
                throw erreur(ligne, e.getMessage());
            }
        }
        return commandes;
    }

    private static void verifierNombreDeMots(Ligne ligne, int attendu) {
        if (ligne.mots().size() != attendu) {
            throw erreur(ligne, attendu + " élément(s) attendu(s), " + ligne.mots().size() + " trouvé(s)");
        }
    }

    private static int entier(Ligne ligne, int index) {
        try {
            return Integer.parseInt(ligne.mots().get(index));
        } catch (NumberFormatException e) {
            throw erreur(ligne, "nombre attendu au lieu de « " + ligne.mots().get(index) + " »");
        }
    }

    private static IllegalArgumentException erreur(Ligne ligne, String message) {
        return new IllegalArgumentException("Ligne " + ligne.numero() + " : " + message);
    }
}
