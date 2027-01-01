package exercice;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PredictionSortieTest {

    private final PredictionSortie exercice = new PredictionSortie("?", "!", 1, "...", "a\nb");

    @Test
    void toleresLesEspacesDeFinEtLesLignesVidesFinales() {
        assertTrue(exercice.verifier(List.of("a  \nb\n\n")));
    }

    @Test
    void respecteLesMajusculesEtLesRetoursALaLigne() {
        assertFalse(exercice.verifier(List.of("A\nb")));
        assertFalse(exercice.verifier(List.of("ab")));
    }
}
