package ui;

import exercice.CorrectionErreur;
import exercice.Exercice;
import exercice.OrdreLignes;
import exercice.PredictionSortie;
import exercice.Qcm;
import exercice.TexteATrous;

/** Choisit le panneau qui correspond à un exercice. C'est le seul endroit à modifier pour un nouveau type. */
public final class FabriquePanneaux {

    private FabriquePanneaux() {
    }

    public static PanneauExercice creer(Exercice exercice) {
        if (exercice instanceof Qcm) {
            return new PanneauQcm((Qcm) exercice);
        }
        if (exercice instanceof TexteATrous) {
            return new PanneauTrous((TexteATrous) exercice);
        }
        if (exercice instanceof CorrectionErreur) {
            return new PanneauErreur((CorrectionErreur) exercice);
        }
        if (exercice instanceof PredictionSortie) {
            return new PanneauSortie((PredictionSortie) exercice);
        }
        if (exercice instanceof OrdreLignes) {
            return new PanneauOrdre((OrdreLignes) exercice);
        }
        // Un nouveau type d'exercice sans panneau : il faut ajouter un if ci-dessus.
        return null;
    }
}
