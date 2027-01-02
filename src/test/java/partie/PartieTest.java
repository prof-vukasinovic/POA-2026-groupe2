package partie;

import exercice.Exercice;
import niveau.Niveau;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PartieTest {

    private final Partie partie = new Partie(new Niveau(1, "print", "...", 60,
            List.of(new ExerciceOui(1), new ExerciceOui(3))));

    @Test
    void additionneLesPointsDesBonnesReponses() {
        assertTrue(partie.repondre(List.of("oui")));
        partie.passerAuSuivant();
        assertFalse(partie.repondre(List.of("non")));

        Resultat resultat = partie.terminer();

        assertEquals(1, resultat.getPointsObtenus());
        assertEquals(4, resultat.getPointsMax());
    }

    @Test
    void ignoreUneDeuxiemeReponseAuMemeExercice() {
        partie.repondre(List.of("non"));
        assertFalse(partie.repondre(List.of("oui")));
        assertEquals(0, partie.getPointsObtenus());
    }

    @Test
    void refuseDeSauterUnExercice() {
        assertFalse(partie.passerAuSuivant());
        assertEquals(1, partie.getNumeroExercice());
    }

    @Test
    void nEstTermineeQuApresLeDernierExercice() {
        partie.repondre(List.of("oui"));
        assertFalse(partie.estTerminee());
        partie.passerAuSuivant();
        partie.repondre(List.of("oui"));
        assertTrue(partie.estTerminee());
    }

    /** Exercice dont la bonne réponse est toujours "oui". */
    private static class ExerciceOui extends Exercice {
        ExerciceOui(int points) {
            super("?", "!", points);
        }

        @Override
        public boolean verifier(List<String> reponses) {
            return reponses.equals(List.of("oui"));
        }
    }

    @Test
    void sauterUnExerciceDonneZeroPointEtPermetDeContinuer() {
        partie.sauter();
        partie.passerAuSuivant();
        assertTrue(partie.repondre(List.of("oui")));
        assertEquals(3, partie.terminer().getPointsObtenus());
    }

    @Test
    void sauterApresAvoirReponduNeChangeRien() {
        partie.repondre(List.of("oui"));
        partie.sauter();
        assertEquals(1, partie.getPointsObtenus());
    }
}
