package ui;

import exercice.Qcm;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanneauQcmTest {

    private final Qcm qcm = new Qcm("?", "!", 1, List.of("a", "b", "c"), 2);
    private final PanneauQcm panneau = new PanneauQcm(qcm);

    @Test
    void estIncompletAuDepart() {
        assertFalse(panneau.estComplet());
    }

    @Test
    void cliquerSurLaBonneOptionDonneUneReponseJuste() {
        panneau.getBoutons().get(1).doClick();
        assertTrue(panneau.estComplet());
        assertTrue(qcm.verifier(panneau.getReponses()));
    }

    @Test
    void neGardeQuUneSeuleOption() {
        panneau.getBoutons().get(0).doClick();
        panneau.getBoutons().get(2).doClick();
        assertEquals(List.of("3"), panneau.getReponses());
    }

    @Test
    void figeEmpecheDeChangerDAvis() {
        panneau.getBoutons().get(0).doClick();
        panneau.figer();
        panneau.getBoutons().get(1).doClick();
        assertEquals(List.of("1"), panneau.getReponses());
    }

    @Test
    void figerMontreLaBonneReponseEtLErreur() {
        panneau.getBoutons().get(0).doClick();
        panneau.figer();
        assertEquals("Ton choix", panneau.getVerdict(0));
        assertEquals("Bonne réponse", panneau.getVerdict(1));
        assertEquals("", panneau.getVerdict(2));
    }
}
