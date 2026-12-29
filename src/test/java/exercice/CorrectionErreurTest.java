package exercice;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CorrectionErreurTest {

    private final CorrectionErreur exercice =
            new CorrectionErreur("?", "!", 1, List.of("int a = 1;", "int b = 2"), 2, "int b = 2;");

    @Test
    void accepteLaBonneLigneCorrigee() {
        assertTrue(exercice.verifier(List.of("2", "int b=2;")));
    }

    @Test
    void refuseLaMauvaiseLigneOuLaMauvaiseCorrection() {
        assertFalse(exercice.verifier(List.of("1", "int b = 2;")));
        assertFalse(exercice.verifier(List.of("2", "int b = 2")));
    }

    @Test
    void refuseUneCorrectionIdentiqueALaLigne() {
        assertFalse(new CorrectionErreur("?", "!", 1, List.of("int a;"), 1, "int  a ;").estCoherent());
    }
}
