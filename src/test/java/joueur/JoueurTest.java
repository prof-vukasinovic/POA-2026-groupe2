package joueur;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JoueurTest {

    private final Joueur joueur = new Joueur("alice", "secret");

    @Test
    void verifieLeMotDePasse() {
        assertTrue(joueur.verifierMotDePasse("secret"));
        assertFalse(joueur.verifierMotDePasse("Secret"));
    }

    @Test
    void seulLePremierNiveauEstOuvertAuDepart() {
        assertTrue(joueur.estDebloque(1));
        assertFalse(joueur.estDebloque(2));
    }

    @Test
    void raterUnNiveauNeDebloquePasLeSuivant() {
        joueur.enregistrer(1, 2, false);
        assertFalse(joueur.estDebloque(2));
    }

    @Test
    void reussirUnNiveauDebloqueLeSuivantSeulement() {
        joueur.enregistrer(1, 5, true);
        assertTrue(joueur.estDebloque(2));
        assertFalse(joueur.estDebloque(3));
    }

    @Test
    void garderLeMeilleurScoreEtLaReussite() {
        joueur.enregistrer(1, 5, true);
        joueur.enregistrer(1, 1, false);
        assertEquals(5, joueur.getMeilleurScore(1));
        assertTrue(joueur.aReussi(1));
    }

    @Test
    void rejouerUnNiveauNAccumulePasLesPoints() {
        joueur.enregistrer(1, 5, true);
        joueur.enregistrer(1, 5, true);
        joueur.enregistrer(2, 3, false);
        assertEquals(8, joueur.getScoreTotal());
        assertEquals(1, joueur.getNombreNiveauxReussis());
    }
}
