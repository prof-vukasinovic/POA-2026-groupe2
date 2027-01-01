package ui;

import exercice.PredictionSortie;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

/** Le programme coloré, et une zone pour écrire ce qu'il affiche. */
public class PanneauSortie extends PanneauExercice {

    private final PredictionSortie exercice;
    private final JTextArea saisie = new JTextArea(3, 30);
    private final JTextArea aide = Style.texte("");

    public PanneauSortie(PredictionSortie exercice) {
        this.exercice = exercice;
        setLayout(new BorderLayout(0, 8));

        JPanel bloc = new JPanel(new GridLayout(0, 1, 0, 2));
        bloc.setBackground(ThemeExercice.FOND_CODE);
        bloc.setBorder(ThemeExercice.carte(ThemeExercice.CONTOUR, 8, 12));
        for (String ligne : exercice.getCode().split("\n")) {
            // Une ligne vide garde sa hauteur.
            JLabel texte = new JLabel(ligne.isEmpty() ? " " : ColorationJava.html(ligne));
            texte.setFont(Style.CODE);
            bloc.add(texte);
        }

        saisie.setFont(Style.CODE);
        saisie.setBorder(ThemeExercice.carte(ThemeExercice.ACCENT, 6, 8));
        aide.setFont(Style.CODE);
        aide.setForeground(Style.JUSTE);
        JPanel bas = new JPanel(new BorderLayout(0, 6));
        bas.add(ThemeExercice.consigne("Écris exactement ce que le programme affiche :"), BorderLayout.NORTH);
        bas.add(saisie, BorderLayout.CENTER);
        bas.add(aide, BorderLayout.SOUTH);

        add(bloc, BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);
    }

    @Override
    public List<String> getReponses() {
        return List.of(saisie.getText());
    }

    @Override
    public boolean estComplet() {
        return !saisie.getText().isBlank();
    }

    @Override
    public void figer() {
        saisie.setEditable(false);
        boolean juste = exercice.verifier(getReponses());
        saisie.setBackground(juste ? ThemeExercice.FOND_JUSTE : ThemeExercice.FOND_FAUX);
        if (!juste) {
            aide.setText("Affichage attendu :\n" + exercice.getSortie());
        }
        revalidate();
    }

    /** Pour les tests. */
    JTextArea getSaisie() {
        return saisie;
    }
}
