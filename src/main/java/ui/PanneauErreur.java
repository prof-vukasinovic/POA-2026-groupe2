package ui;

import exercice.CorrectionErreur;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.util.List;

/** On clique sur la ligne fautive, puis on la réécrit dans le champ. */
public class PanneauErreur extends PanneauExercice {

    private final List<String> lignes;
    private final int ligneFautive;
    private final String solution;
    private final JList<String> liste;
    private final JTextField correction = new JTextField();
    private final JLabel aide = new JLabel();
    private boolean fige;

    public PanneauErreur(CorrectionErreur exercice) {
        this.lignes = exercice.getLignes();
        this.ligneFautive = exercice.getLigneFautive();
        this.solution = exercice.getCorrection();
        setLayout(new BorderLayout(0, 8));

        DefaultListModel<String> modele = new DefaultListModel<>();
        for (int i = 0; i < lignes.size(); i++) {
            modele.addElement((i + 1) + " | " + lignes.get(i));
        }
        liste = new JList<>(modele);
        liste.setFont(Style.CODE);
        liste.setBackground(ThemeExercice.FOND_CODE);
        liste.setVisibleRowCount(lignes.size());
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        liste.setCellRenderer(new Ligne());
        liste.addListSelectionListener(e -> {
            int indice = liste.getSelectedIndex();
            correction.setText(indice < 0 ? "" : lignes.get(indice).trim());
        });

        correction.setFont(Style.CODE);
        correction.setBorder(ThemeExercice.carte(ThemeExercice.ACCENT, 4, 8));
        JPanel saisie = new JPanel(new BorderLayout(8, 0));
        JLabel etiquette = new JLabel("Ligne corrigée :");
        etiquette.setFont(Style.TEXTE);
        saisie.add(etiquette, BorderLayout.WEST);
        saisie.add(correction, BorderLayout.CENTER);

        aide.setFont(Style.CODE);
        aide.setForeground(Style.JUSTE);
        JPanel bas = new JPanel(new BorderLayout(0, 6));
        bas.add(saisie, BorderLayout.NORTH);
        bas.add(aide, BorderLayout.SOUTH);

        JScrollPane defilement = new JScrollPane(liste);
        defilement.setBorder(BorderFactory.createLineBorder(ThemeExercice.CONTOUR));

        add(ThemeExercice.consigne("Clique sur la ligne fautive, puis réécris-la."), BorderLayout.NORTH);
        add(defilement, BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);
    }

    /** Une ligne du programme : numéro, code coloré, et fond qui indique le choix puis la correction. */
    private class Ligne extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> l, Object valeur, int indice,
                                                      boolean choisie, boolean focus) {
            super.getListCellRendererComponent(l, valeur, indice, choisie, focus);
            String numero = String.format("%2d", indice + 1).replace(" ", "&nbsp;");
            String code = ColorationJava.html(lignes.get(indice)).replace("<html><nobr>", "");
            setText("<html><nobr><font color='#8a93a6'>" + numero + "</font>&nbsp;&nbsp;&nbsp;" + code);
            setEnabled(true);
            setFont(Style.CODE);
            setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
            setForeground(Color.BLACK);
            setBackground(fond(indice, choisie));
            return this;
        }
    }

    private Color fond(int indice, boolean choisie) {
        if (fige && indice + 1 == ligneFautive) {
            return ThemeExercice.FOND_JUSTE;
        }
        if (choisie) {
            return fige ? ThemeExercice.FOND_FAUX : ThemeExercice.FOND_CHOIX;
        }
        return ThemeExercice.FOND_CODE;
    }

    /** Le numéro de la ligne choisie (à partir de 1), puis la ligne corrigée. */
    @Override
    public List<String> getReponses() {
        return List.of(String.valueOf(liste.getSelectedIndex() + 1), correction.getText());
    }

    @Override
    public boolean estComplet() {
        return !liste.isSelectionEmpty() && !correction.getText().isBlank();
    }

    /** Surligne en vert la ligne fautive et donne sa correction. */
    @Override
    public void figer() {
        fige = true;
        liste.setEnabled(false);
        correction.setEditable(false);
        aide.setText("Ligne " + ligneFautive + " corrigée :  " + solution);
        liste.repaint();
        revalidate();
    }

    /** Pour les tests. */
    JList<String> getListe() {
        return liste;
    }

    /** Pour les tests. */
    JTextField getCorrection() {
        return correction;
    }

    /** Pour les tests. */
    String getAide() {
        return aide.getText();
    }
}
