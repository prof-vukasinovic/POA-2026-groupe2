package ui;

import exercice.Qcm;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.util.ArrayList;
import java.util.List;

/** Une carte par option. On choisit à la souris ou avec les touches 1 à 9. */
public class PanneauQcm extends PanneauExercice {

    private final int bonneReponse;
    private final List<JRadioButton> boutons = new ArrayList<>();
    private final List<JPanel> cartes = new ArrayList<>();
    private final List<JLabel> verdicts = new ArrayList<>();

    public PanneauQcm(Qcm qcm) {
        this.bonneReponse = qcm.getBonneReponse();
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));

        JPanel liste = new JPanel(new GridLayout(0, 1, 0, 8));
        ButtonGroup groupe = new ButtonGroup();
        for (String option : qcm.getOptions()) {
            liste.add(creerCarte(option, groupe));
        }
        add(ThemeExercice.consigne("Choisis une réponse (clic, ou touches 1 à "
                + Math.min(9, boutons.size()) + ")."), BorderLayout.NORTH);
        add(liste, BorderLayout.CENTER);
    }

    private JPanel creerCarte(String option, ButtonGroup groupe) {
        JRadioButton bouton = new JRadioButton(option);
        bouton.setFont(Style.CODE);
        bouton.setOpaque(false);
        JLabel verdict = new JLabel();
        verdict.setFont(Style.TEXTE);
        JPanel carte = new JPanel(new BorderLayout(10, 0));
        colorer(carte, ThemeExercice.FOND, ThemeExercice.CONTOUR);
        carte.add(bouton, BorderLayout.CENTER);
        carte.add(verdict, BorderLayout.EAST);

        groupe.add(bouton);
        boutons.add(bouton);
        cartes.add(carte);
        verdicts.add(verdict);

        // La carte choisie se colore ; celle qu'on quitte redevient blanche.
        bouton.addItemListener(e -> {
            boolean choisie = e.getStateChange() == ItemEvent.SELECTED;
            colorer(carte, choisie ? ThemeExercice.FOND_CHOIX : ThemeExercice.FOND,
                    choisie ? ThemeExercice.ACCENT : ThemeExercice.CONTOUR);
        });
        if (boutons.size() <= 9) {
            ajouterRaccourci(boutons.size(), bouton);
        }
        return carte;
    }

    private void ajouterRaccourci(int numero, JRadioButton bouton) {
        String nom = "option" + numero;
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke((char) ('0' + numero)), nom);
        getActionMap().put(nom, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bouton.doClick();
            }
        });
    }

    private static void colorer(JPanel carte, Color fond, Color contour) {
        carte.setBackground(fond);
        carte.setBorder(ThemeExercice.carte(contour, 8, 12));
    }

    /** Le numéro de l'option choisie, à partir de 1. */
    @Override
    public List<String> getReponses() {
        List<String> reponses = new ArrayList<>();
        for (int i = 0; i < boutons.size(); i++) {
            if (boutons.get(i).isSelected()) {
                reponses.add(String.valueOf(i + 1));
            }
        }
        return reponses;
    }

    @Override
    public boolean estComplet() {
        return !getReponses().isEmpty();
    }

    /** Bloque les choix, puis montre la bonne réponse et l'éventuelle erreur du joueur. */
    @Override
    public void figer() {
        for (int i = 0; i < boutons.size(); i++) {
            boutons.get(i).setEnabled(false);
            if (i + 1 == bonneReponse) {
                colorer(cartes.get(i), ThemeExercice.FOND_JUSTE, Style.JUSTE);
                verdicts.get(i).setText("Bonne réponse");
                verdicts.get(i).setForeground(Style.JUSTE);
            } else if (boutons.get(i).isSelected()) {
                colorer(cartes.get(i), ThemeExercice.FOND_FAUX, Style.FAUX);
                verdicts.get(i).setText("Ton choix");
                verdicts.get(i).setForeground(Style.FAUX);
            }
        }
    }

    /** Pour les tests. */
    List<JRadioButton> getBoutons() {
        return boutons;
    }

    /** Pour les tests. */
    String getVerdict(int indice) {
        return verdicts.get(indice).getText();
    }
}
