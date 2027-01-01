package ui;

import exercice.OrdreLignes;
import exercice.PredictionSortie;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NouveauxPanneauxTest {

    @Test
    void laSortieSaisieEstTransmise() {
        PredictionSortie exercice = new PredictionSortie("?", "!", 1, "print(1);", "1");
        PanneauSortie panneau = (PanneauSortie) FabriquePanneaux.creer(exercice);
        assertFalse(panneau.estComplet());
        panneau.getSaisie().setText("1");
        assertTrue(exercice.verifier(panneau.getReponses()));
    }

    @Test
    void monterUneLigneChangeLOrdre() {
        OrdreLignes exercice = new OrdreLignes("?", "!", 1, List.of("a();", "b();"));
        assertInstanceOf(PanneauOrdre.class, FabriquePanneaux.creer(exercice));
        PanneauOrdre panneau = new PanneauOrdre(exercice);
        panneau.getListe().setSelectedIndex(1);
        panneau.getMonter().doClick();
        assertTrue(panneau.estComplet());
        assertTrue(exercice.verifier(panneau.getReponses()));
    }
}
