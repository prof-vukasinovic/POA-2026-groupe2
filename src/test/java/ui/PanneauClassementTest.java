package ui;

import joueur.Classement;
import joueur.GestionComptes;
import joueur.Joueur;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.swing.JTable;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PanneauClassementTest {

    @TempDir
    Path dossier;

    @Test
    void afficheLesJoueursDansLOrdreEtSelectionneLeJoueurConnecte() {
        GestionComptes comptes = Donnees.comptes(dossier);
        Joueur alice = comptes.creerCompte("alice", "secret123");
        Joueur bob = comptes.creerCompte("bob", "secret123");
        comptes.enregistrerScore(bob, 1, 5, true);

        JTable table = new PanneauClassement(Classement.calculer(comptes.getJoueurs()), alice).getTable();

        assertEquals(2, table.getRowCount());
        assertEquals("bob", table.getValueAt(0, 1));
        assertEquals(5, table.getValueAt(0, 2));
        assertEquals(1, table.getSelectedRow());
        assertFalse(table.isCellEditable(0, 1));
    }
}
