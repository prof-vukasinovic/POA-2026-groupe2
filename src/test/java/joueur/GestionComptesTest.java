package joueur;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestionComptesTest {

    @TempDir
    Path dossier;

    private GestionComptes ouvrir() {
        DepotJoueurs depot = new DepotJoueurs(dossier.resolve("joueurs.json"));
        return new GestionComptes(depot, depot.charger());
    }

    /** Un dépôt qui ne peut pas écrire : son « fichier » est un dossier. */
    private GestionComptes ouvrirSansPouvoirEcrire() {
        return new GestionComptes(new DepotJoueurs(dossier), List.of());
    }

    @Test
    void creerPuisSeConnecter() {
        GestionComptes comptes = ouvrir();
        Joueur cree = comptes.creerCompte("alice", "secret123");
        assertSame(cree, comptes.connecter("alice", "secret123"));
    }

    @Test
    void lePseudoNeTientPasCompteDesMajuscules() {
        GestionComptes comptes = ouvrir();
        comptes.creerCompte("Alice", "secret123");
        assertEquals("Alice", comptes.connecter("alice", "secret123").getPseudo());
        assertNull(comptes.creerCompte("ALICE", "autre123"));
    }

    @Test
    void refuseUnMauvaisMotDePasseOuUnPseudoInconnu() {
        GestionComptes comptes = ouvrir();
        comptes.creerCompte("alice", "secret123");
        assertNull(comptes.connecter("alice", "faux"));
        assertNull(comptes.connecter("bob", "secret123"));
    }

    @Test
    void expliqueChaqueRefusDeCreation() {
        GestionComptes comptes = ouvrir();
        comptes.creerCompte("alice", "secret123");
        assertTrue(comptes.verifierCreation("al", "secret123").startsWith("Le pseudo doit"));
        assertTrue(comptes.verifierCreation("élodie", "secret123").startsWith("Le pseudo doit"));
        assertTrue(comptes.verifierCreation("bob", "12345").startsWith("Le mot de passe doit"));
        // En JSON, le point-virgule n'a rien de spécial : il est accepté.
        assertEquals("", comptes.verifierCreation("bob", "abc;defg"));
        assertTrue(comptes.verifierCreation("alice", "secret123").contains("déjà pris"));
        assertEquals("", comptes.verifierCreation("bob", "secret123"));
        assertNull(comptes.creerCompte("bob", "12345"));
    }

    @Test
    void lesComptesEtLesScoresSurviventAuRedemarrage() {
        GestionComptes avant = ouvrir();
        Joueur alice = avant.creerCompte("alice", "secret123");
        assertTrue(avant.enregistrerScore(alice, 1, 5, true));

        Joueur relue = ouvrir().connecter("alice", "secret123");
        assertEquals(5, relue.getMeilleurScore(1));
        assertTrue(relue.estDebloque(2));
    }

    @Test
    void unCompteNonEnregistreNExistePas() {
        GestionComptes comptes = ouvrirSansPouvoirEcrire();
        assertNull(comptes.creerCompte("alice", "secret123"));
        assertTrue(comptes.getJoueurs().isEmpty());
    }

    @Test
    void signaleUnScoreQuiNAPasPuEtreEcrit() {
        assertFalse(ouvrirSansPouvoirEcrire().enregistrerScore(new Joueur("alice", "secret123"), 1, 5, true));
    }

    @Test
    void supprimerUnCompteLEffaceDuFichier() {
        GestionComptes comptes = ouvrir();
        Joueur alice = comptes.creerCompte("alice", "secret123");
        comptes.creerCompte("bob", "secret123");

        assertTrue(comptes.supprimerCompte(alice, "secret123"));

        GestionComptes relu = ouvrir();
        assertEquals(1, relu.getJoueurs().size());
        assertNull(relu.connecter("alice", "secret123"));
        // Le pseudo est de nouveau libre.
        assertNotNull(relu.creerCompte("alice", "autre123"));
    }

    @Test
    void neSupprimePasSansLeBonMotDePasse() {
        GestionComptes comptes = ouvrir();
        Joueur alice = comptes.creerCompte("alice", "secret123");
        assertFalse(comptes.supprimerCompte(alice, "faux"));
        assertEquals(1, ouvrir().getJoueurs().size());
    }

    @Test
    void lInviteProgresseSansRienEcrireNiApparaitre() {
        GestionComptes comptes = ouvrir();
        Joueur invite = comptes.jouerEnInvite();
        assertTrue(invite.estInvite());

        assertTrue(comptes.enregistrerScore(invite, 1, 5, true));

        assertTrue(invite.estDebloque(2));
        assertTrue(comptes.getJoueurs().isEmpty());
        assertFalse(Files.exists(dossier.resolve("joueurs.json")));
    }

    @Test
    void lInviteNePeutPasEtreConnecteNiSupprime() {
        GestionComptes comptes = ouvrir();
        Joueur invite = comptes.jouerEnInvite();
        assertNull(comptes.connecter("Invité", ""));
        assertFalse(comptes.supprimerCompte(invite, ""));
    }
}
