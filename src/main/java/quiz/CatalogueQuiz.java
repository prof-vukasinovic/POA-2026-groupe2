/**
 * Les quiz de révision par notion (une Serie de QCM) et leur catalogue.
 */
package quiz;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/** Tous les quiz de révision, un par notion. */
public class CatalogueQuiz {

    private static final Logger LOG = LogManager.getLogger(CatalogueQuiz.class);

    private final List<Quiz> quiz = new ArrayList<>();

    /** @return faux (et rien n'est ajouté) si un quiz porte déjà sur cette notion, ou s'il est mal construit */
    public boolean ajouter(Quiz nouveau) {
        if (!nouveau.estCoherent()) {
            LOG.error("« {} » refusé : il est vide ou mal construit", nouveau.getNotion());
            return false;
        }
        for (Quiz existant : quiz) {
            if (existant.getNotion().equalsIgnoreCase(nouveau.getNotion())) {
                LOG.error("Deux quiz sur la notion « {} »", nouveau.getNotion());
                return false;
            }
        }
        quiz.add(nouveau);
        LOG.debug("Quiz « {} » ajouté, {} question(s)", nouveau.getNotion(), nouveau.getExercices().size());
        return true;
    }

    public List<Quiz> getQuiz() {
        return new ArrayList<>(quiz);
    }
}