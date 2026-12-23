package joueur;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassementTest {

    private static Joueur joueur(String pseudo, int points, boolean reussi) {
        Joueur joueur = new Joueur(pseudo, "secret123");
        if (points > 0) {
            joueur.enregistrer(1, points, reussi);
        }
        return joueur;
    }

    @Test
    void lePlusDePointsEnPremier() {
        List<LigneClassement> lignes = Classement.calculer(List.of(
                joueur("bob", 2, false), joueur("alice", 5, true), joueur("chloe", 0, false)));
        assertEquals("alice", lignes.get(0).getPseudo());
        assertEquals("bob", lignes.get(1).getPseudo());
        assertEquals(3, lignes.get(2).getRang());
    }

    @Test
    void aPointsEgauxLesNiveauxReussisDepartagent() {
        List<LigneClassement> lignes = Classement.calculer(List.of(
                joueur("bob", 3, false), joueur("alice", 3, true)));
        assertEquals("alice", lignes.get(0).getPseudo());
        assertEquals(2, lignes.get(1).getRang());
    }

    @Test
    void lesExAequoPartagentLeRang() {
        List<LigneClassement> lignes = Classement.calculer(List.of(
                joueur("bob", 3, true), joueur("alice", 3, true), joueur("chloe", 1, false)));
        assertEquals("alice", lignes.get(0).getPseudo());
        assertEquals(1, lignes.get(1).getRang());
        assertEquals(3, lignes.get(2).getRang());
    }
}
