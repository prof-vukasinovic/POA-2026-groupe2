package exercice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NormaliseurCodeTest {

    @Test
    void ignoreLesEspacesInutiles() {
        assertTrue(NormaliseurCode.equivalents("int x=5;", "  int   x = 5 ; "));
    }

    @Test
    void gardeLEspaceEntreDeuxMots() {
        assertFalse(NormaliseurCode.equivalents("int x;", "intx;"));
    }

    @Test
    void gardeLEspaceEntreDeuxOperateurs() {
        assertFalse(NormaliseurCode.equivalents("a++;", "a+ +;"));
    }

    @Test
    void neToucheNiAuxChainesNiAuxCaracteres() {
        assertFalse(NormaliseurCode.equivalents("print(\"a b\");", "print(\"ab\");"));
        assertFalse(NormaliseurCode.equivalents("char c = ' ';", "char c = '';"));
        assertFalse(NormaliseurCode.equivalents("\"a\\\" b\"", "\"a\\\"b\""));
    }

    @Test
    void ignoreLesCommentaires() {
        assertTrue(NormaliseurCode.equivalents("int x = 5;", "int x = 5; // mon age"));
        assertTrue(NormaliseurCode.equivalents("int x = 5;", "int/* entier */x = 5;"));
        assertFalse(NormaliseurCode.equivalents("\"http://a\"", "\"http:\""));
    }
}
