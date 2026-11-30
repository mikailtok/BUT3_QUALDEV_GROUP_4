package modele;

import interfaces.IInstructionVol;

import java.util.List;

/** Un drone et la liste des instructions lues dans un fichier. */
public record PlanDeVol(Drone drone, List<IInstructionVol> instructions) {

    public PlanDeVol {
        instructions = List.copyOf(instructions);
    }
}
