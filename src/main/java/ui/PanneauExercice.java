package ui;

import javax.swing.JPanel;
import java.util.List;

/** La zone de réponse d'un exercice. Chaque type d'exercice a son panneau. */
public abstract class PanneauExercice extends JPanel {

    /** Les réponses saisies, dans l'ordre attendu par Exercice.verifier(). */
    public abstract List<String> getReponses();

    /** Vrai si le joueur a répondu à tout. */
    public abstract boolean estComplet();

    /** Empêche de modifier la réponse une fois qu'elle est validée. */
    public abstract void figer();
}
