package ui;

import joueur.Classement;
import joueur.GestionComptes;
import joueur.Joueur;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanneauProfilTest {

    @TempDir
    Path dossier;

    private final FausseNavigation navigation = new FausseNavigation();
    private GestionComptes comptes;

    private PanneauProfil creer() {
        comptes = Donnees.comptes(dossier);
        Joueur joueur = comptes.creerCompte("alice", "secret123");
        return new PanneauProfil(comptes, joueur, List.of(Donnees.niveau(1)),
                Classement.calculer(comptes.getJoueurs()), navigation);
    }

    @Test
    void seDeconnecterRevientALaConnexion() {
        creer().getBoutonDeconnexion().doClick();
        assertTrue(navigation.connexionDemandee);
    }

    @Test
    void supprimerAvecLeBonMotDePasseEffaceLeCompte() {
        PanneauProfil profil = creer();
        profil.getChampConfirmation().setText("secret123");
        profil.getBoutonSuppression().doClick();
        assertTrue(navigation.connexionDemandee);
        assertTrue(comptes.getJoueurs().isEmpty());
    }

    @Test
    void unMauvaisMotDePasseNeSupprimeRien() {
        PanneauProfil profil = creer();
        profil.getChampConfirmation().setText("faux");
        profil.getBoutonSuppression().doClick();
        assertFalse(navigation.connexionDemandee);
        assertEquals(1, comptes.getJoueurs().size());
        assertEquals("Le compte n'a pas été supprimé : vérifie ton mot de passe.", profil.getMessage());
    }
}
