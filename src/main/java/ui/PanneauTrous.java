package ui;

import exercice.NormaliseurCode;
import exercice.TexteATrous;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

/** Le code coloré, avec un champ de saisie à la place de chaque trou. */
public class PanneauTrous extends PanneauExercice {

    private static final int LARGEUR_CHAMP = 8;

    private final List<String> solutions;
    private final List<JTextField> champs = new ArrayList<>();
    private final JLabel aide = new JLabel();

    public PanneauTrous(TexteATrous exercice) {
        this.solutions = exercice.getSolutions();
        setLayout(new BorderLayout(0, 8));

        JPanel bloc = new JPanel(new GridLayout(0, 1));
        bloc.setBackground(ThemeExercice.FOND_CODE);
        bloc.setBorder(ThemeExercice.carte(ThemeExercice.CONTOUR, 8, 12));
        for (String ligne : exercice.getCode().split("\n")) {
            bloc.add(creerLigne(ligne));
        }
        aide.setFont(Style.CODE);
        aide.setForeground(Style.JUSTE);

        add(ThemeExercice.consigne("Complète chaque case du programme."), BorderLayout.NORTH);
        add(bloc, BorderLayout.CENTER);
        add(aide, BorderLayout.SOUTH);
    }

    private JPanel creerLigne(String ligne) {
        JPanel panneau = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 3));
        panneau.setOpaque(false);
        int debut = 0;
        while (true) {
            int trou = ligne.indexOf(TexteATrous.TROU, debut);
            int fin = trou < 0 ? ligne.length() : trou;
            JLabel texte = new JLabel(ColorationJava.html(ligne, debut, fin));
            texte.setFont(Style.CODE);
            panneau.add(texte);
            if (trou < 0) {
                return panneau;
            }
            JTextField champ = creerChamp();
            champs.add(champ);
            panneau.add(champ);
            debut = trou + TexteATrous.TROU.length();
        }
    }

    /** Un champ qui s'élargit quand la réponse est longue (sans révéler la longueur attendue). */
    private JTextField creerChamp() {
        JTextField champ = new JTextField(LARGEUR_CHAMP);
        champ.setFont(Style.CODE);
        champ.setBorder(ThemeExercice.carte(ThemeExercice.ACCENT, 2, 6));
        champ.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                ajuster(champ);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                ajuster(champ);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                ajuster(champ);
            }
        });
        return champ;
    }

    private void ajuster(JTextField champ) {
        champ.setColumns(Math.max(LARGEUR_CHAMP, champ.getText().length() + 1));
        revalidate();
    }

    @Override
    public List<String> getReponses() {
        List<String> reponses = new ArrayList<>();
        for (JTextField champ : champs) {
            reponses.add(champ.getText());
        }
        return reponses;
    }

    @Override
    public boolean estComplet() {
        for (JTextField champ : champs) {
            if (champ.getText().isBlank()) {
                return false;
            }
        }
        return true;
    }

    /** Colore chaque case (vert : juste, rouge : faux) et donne les solutions s'il y a une erreur. */
    @Override
    public void figer() {
        boolean toutJuste = true;
        for (int i = 0; i < champs.size(); i++) {
            JTextField champ = champs.get(i);
            champ.setEditable(false);
            boolean juste = NormaliseurCode.equivalents(solutions.get(i), champ.getText());
            toutJuste &= juste;
            champ.setBackground(juste ? ThemeExercice.FOND_JUSTE : ThemeExercice.FOND_FAUX);
            champ.setBorder(ThemeExercice.carte(juste ? Style.JUSTE : Style.FAUX, 2, 6));
        }
        if (!toutJuste) {
            aide.setText("Solution, dans l'ordre :  " + String.join("   |   ", solutions));
        }
        revalidate();
    }

    /** Pour les tests. */
    List<JTextField> getChamps() {
        return champs;
    }

    /** Pour les tests. */
    String getAide() {
        return aide.getText();
    }
}
