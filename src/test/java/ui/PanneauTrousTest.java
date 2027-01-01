package ui;

import exercice.TexteATrous;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanneauTrousTest {

    private final TexteATrous exercice =
            new TexteATrous("?", "!", 1, "___ x = 1;\nprint(___);", List.of("int", "x"));
    private final PanneauTrous panneau = new PanneauTrous(exercice);

    @Test
    void creeUnChampParTrou() {
        assertEquals(2, panneau.getChamps().size());
    }

    @Test
    void resteIncompletTantQuUnChampEstVide() {
        panneau.getChamps().get(0).setText("int");
        assertFalse(panneau.estComplet());
        panneau.getChamps().get(1).setText("x");
        assertTrue(panneau.estComplet());
    }

    @Test
    void lesReponsesSuiventLOrdreDesTrous() {
        panneau.getChamps().get(0).setText("int");
        panneau.getChamps().get(1).setText("x");
        assertTrue(exercice.verifier(panneau.getReponses()));
    }

    @Test
    void figerDonneLaSolutionSeulementEnCasDErreur() {
        panneau.getChamps().get(0).setText("int");
        panneau.getChamps().get(1).setText("x");
        panneau.figer();
        assertEquals("", panneau.getAide());

        PanneauTrous autre = new PanneauTrous(exercice);
        autre.figer();
        assertTrue(autre.getAide().contains("int"));
    }
}
