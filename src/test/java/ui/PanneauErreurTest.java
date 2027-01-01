package ui;

import exercice.CorrectionErreur;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanneauErreurTest {

    private final CorrectionErreur exercice =
            new CorrectionErreur("?", "!", 1, List.of("int a = 1;", "    int b = 2"), 2, "int b = 2;");
    private final PanneauErreur panneau = new PanneauErreur(exercice);

    @Test
    void estIncompletAuDepart() {
        assertFalse(panneau.estComplet());
    }

    @Test
    void choisirUneLigneLaRecopieDansLeChamp() {
        panneau.getListe().setSelectedIndex(1);
        assertEquals("int b = 2", panneau.getCorrection().getText());
    }

    @Test
    void corrigerLaBonneLigneDonneUneReponseJuste() {
        panneau.getListe().setSelectedIndex(1);
        panneau.getCorrection().setText("int b = 2;");
        assertTrue(panneau.estComplet());
        assertTrue(exercice.verifier(panneau.getReponses()));
    }

    @Test
    void annulerLaSelectionNeProvoquePasDErreur() {
        panneau.getListe().setSelectedIndex(1);
        panneau.getListe().clearSelection();
        assertFalse(panneau.estComplet());
    }

    @Test
    void figerDonneLaCorrection() {
        panneau.figer();
        assertTrue(panneau.getAide().contains("int b = 2;"));
    }
}
