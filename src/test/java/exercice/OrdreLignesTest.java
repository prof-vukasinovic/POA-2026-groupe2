package exercice;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrdreLignesTest {

    private final OrdreLignes exercice = new OrdreLignes("?", "!", 1, List.of("int x = 1;", "x++;"));

    @Test
    void neProposeJamaisLaSolutionAuDepart() {
        assertFalse(exercice.verifier(exercice.getLignesMelangees()));
    }

    @Test
    void accepteLeBonOrdre() {
        assertTrue(exercice.verifier(List.of("int x = 1;", "x++;")));
    }

    @Test
    void refuseDesLignesToutesIdentiques() {
        assertFalse(new OrdreLignes("?", "!", 1, List.of("}", "}")).estCoherent());
    }
}
