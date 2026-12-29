package exercice;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QcmTest {

    private final Qcm qcm = new Qcm("?", "!", 1, List.of("a", "b", "c"), 2);

    @Test
    void accepteLaBonneReponse() {
        assertTrue(qcm.verifier(List.of(" 2 ")));
    }

    @Test
    void refuseUneMauvaiseReponseOuDuTexte() {
        assertFalse(qcm.verifier(List.of("1")));
        assertFalse(qcm.verifier(List.of("abc")));
    }

    @Test
    void refuseUneBonneReponseHorsLimites() {
        assertFalse(new Qcm("?", "!", 1, List.of("a", "b"), 3).estCoherent());
    }

    @Test
    void refuseDesOptionsVidesOuEnDouble() {
        assertFalse(new Qcm("?", "!", 1, List.of("a", "a"), 1).estCoherent());
        assertFalse(new Qcm("?", "!", 1, List.of("a", " "), 1).estCoherent());
    }
}
