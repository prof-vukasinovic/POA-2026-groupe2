package ui;

import exercice.OrdreLignes;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** On choisit une ligne, puis on la monte ou la descend. */
public class PanneauOrdre extends PanneauExercice {

    private final OrdreLignes exercice;
    private final DefaultListModel<String> modele = new DefaultListModel<>();
    private final JList<String> liste = new JList<>(modele);
    private final JButton monter = new JButton("Monter");
    private final JButton descendre = new JButton("Descendre");
    private final JPanel boutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    private boolean modifie;

    public PanneauOrdre(OrdreLignes exercice) {
        this.exercice = exercice;
        setLayout(new BorderLayout(0, 8));
        for (String ligne : exercice.getLignesMelangees()) {
            modele.addElement(ligne);
        }
        liste.setFont(Style.CODE);
        liste.setBackground(ThemeExercice.FOND_CODE);
        liste.setSelectionBackground(ThemeExercice.FOND_CHOIX);
        liste.setSelectionForeground(Color.BLACK);
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        liste.setVisibleRowCount(modele.size());
        liste.setFixedCellHeight(26);
        liste.setBorder(ThemeExercice.carte(ThemeExercice.CONTOUR, 4, 10));

        monter.addActionListener(e -> deplacer(-1));
        descendre.addActionListener(e -> deplacer(1));
        boutons.add(monter);
        boutons.add(descendre);

        add(ThemeExercice.consigne("Sélectionne une ligne, puis déplace-la."), BorderLayout.NORTH);
        add(liste, BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);
    }

    private void deplacer(int sens) {
        int depart = liste.getSelectedIndex();
        int arrivee = depart + sens;
        if (depart < 0 || arrivee < 0 || arrivee >= modele.size()) {
            return;
        }
        String ligne = modele.remove(depart);
        modele.add(arrivee, ligne);
        liste.setSelectedIndex(arrivee);
        modifie = true;
    }

    @Override
    public List<String> getReponses() {
        return new ArrayList<>(Collections.list(modele.elements()));
    }

    /** Le joueur doit avoir déplacé au moins une ligne. */
    @Override
    public boolean estComplet() {
        return modifie;
    }

    /** En cas d'erreur, la liste est remise dans le bon ordre pour que le joueur la voie. */
    @Override
    public void figer() {
        boolean juste = exercice.verifier(getReponses());
        if (!juste) {
            modele.clear();
            exercice.getLignes().forEach(modele::addElement);
            boutons.removeAll();
            boutons.add(ThemeExercice.consigne("Voici le bon ordre."));
        }
        liste.clearSelection();
        liste.setBackground(juste ? ThemeExercice.FOND_JUSTE : ThemeExercice.FOND_CODE);
        liste.setFocusable(false);
        monter.setEnabled(false);
        descendre.setEnabled(false);
        revalidate();
        repaint();
    }

    /** Pour les tests. */
    JList<String> getListe() {
        return liste;
    }

    /** Pour les tests. */
    JButton getMonter() {
        return monter;
    }
}
