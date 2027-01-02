package ui;

import joueur.Joueur;
import joueur.LigneClassement;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.List;

/** Onglet Classement : tous les joueurs, la ligne du joueur connecté est sélectionnée. */
public class PanneauClassement extends JPanel {

    private static final String[] COLONNES = {"Rang", "Joueur", "Points", "Niveaux réussis"};

    private final JTable table;

    public PanneauClassement(List<LigneClassement> lignes, Joueur joueur) {
        setLayout(new BorderLayout(0, 10));
        setBorder(Style.marge(20));
        add(Style.texte("Points = somme de tes meilleurs scores sur chaque niveau."), BorderLayout.NORTH);

        DefaultTableModel modele = new DefaultTableModel(COLONNES, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
        for (LigneClassement ligne : lignes) {
            modele.addRow(new Object[] {ligne.getRang(), ligne.getPseudo(), ligne.getScore(), ligne.getNiveauxReussis()});
        }
        table = new JTable(modele);
        table.setFont(Style.TEXTE);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setFont(Style.TEXTE);
        for (int i = 0; i < lignes.size(); i++) {
            if (lignes.get(i).getPseudo().equals(joueur.getPseudo())) {
                table.setRowSelectionInterval(i, i);
            }
        }
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    /** Pour les tests. */
    JTable getTable() {
        return table;
    }
}
