package quiz;

import exercice.Exercice;
import exercice.Qcm;
import exercice.Serie;

import java.util.ArrayList;
import java.util.List;

/**
 * Une série de QCM sur une notion, pour réviser.
 * Un quiz est toujours accessible et ne compte pas dans le classement.
 */
public class Quiz extends Serie {

    /** Un quiz sert à réviser : on l'affiche comme réussi à partir de la moitié des points. */
    public static final int SEUIL = 50;

    /** Le constructeur n'accepte que des QCM ; Serie, elle, les range comme de simples exercices. */
    public Quiz(String notion, String rappel, List<Qcm> questions) {
        super(notion, rappel, SEUIL, new ArrayList<Exercice>(questions));
    }

    @Override
    public String getTitre() {
        return "Quiz : " + this.getNotion();
    }
}