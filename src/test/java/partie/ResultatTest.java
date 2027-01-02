package partie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultatTest {

    @Test
    void calculeLePourcentage() {
        assertEquals(66, new Resultat(2, 3, 60).pourcentage());
    }

    @Test
    void leSeuilExactSuffit() {
        assertTrue(new Resultat(6, 10, 60).reussi());
        assertFalse(new Resultat(5, 10, 60).reussi());
    }

    @Test
    void unNiveauSansPointNeDiviseJamaisParZero() {
        assertEquals(0, new Resultat(0, 0, 60).pourcentage());
    }
}
