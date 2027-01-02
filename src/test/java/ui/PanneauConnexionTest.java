package ui;

import joueur.GestionComptes;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PanneauConnexionTest {

    @TempDir
    Path dossier;

    private final FausseNavigation navigation = new FausseNavigation();

    private PanneauConnexion remplir(GestionComptes comptes, String pseudo, String motDePasse) {
        PanneauConnexion panneau = new PanneauConnexion(comptes, navigation);
        panneau.getChampPseudo().setText(pseudo);
        panneau.getChampMotDePasse().setText(motDePasse);
        return panneau;
    }

    @Test
    void creerUnCompteOuvreLaSession() {
        remplir(Donnees.comptes(dossier), " alice ", "secret123").getBoutonCreation().doClick();
        assertEquals("alice", navigation.joueurConnecte.getPseudo());
    }

    @Test
    void seConnecterOuvreLaSession() {
        GestionComptes comptes = Donnees.comptes(dossier);
        comptes.creerCompte("alice", "secret123");
        remplir(comptes, "alice", "secret123").getBoutonConnexion().doClick();
        assertEquals("alice", navigation.joueurConnecte.getPseudo());
    }

    @Test
    void unRefusAfficheLeMessageEtVideLeMotDePasse() {
        PanneauConnexion panneau = remplir(Donnees.comptes(dossier), "alice", "secret123");
        panneau.getBoutonConnexion().doClick();
        assertNull(navigation.joueurConnecte);
        assertEquals("Pseudo ou mot de passe incorrect.", panneau.getMessage());
        assertEquals(0, panneau.getChampMotDePasse().getPassword().length);
    }

    @Test
    void jouerSansCompteOuvreUneSessionInvite() {
        remplir(Donnees.comptes(dossier), "", "").getBoutonInvite().doClick();
        assertTrue(navigation.joueurConnecte.estInvite());
    }
}
