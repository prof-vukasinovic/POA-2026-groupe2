package partie;

import exercice.Exercice;
import exercice.Serie;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

/**
 * L'état d'un niveau ou d'un quiz en cours : exercice courant et score.
 * Cette classe ne connaît pas Swing : l'interface lui transmet les réponses et l'interroge.
 */
public class Partie {

    private static final Logger LOG = LogManager.getLogger(Partie.class);

    private final Serie serie;
    private int indice = 0;
    private int pointsObtenus = 0;
    private boolean dejaRepondu = false;

    public Partie(Serie serie) {
        this.serie = serie;
        LOG.info("Début de « {} »", serie.getTitre());
    }

    public Serie getSerie() {
        return serie;
    }

    public Exercice getExerciceCourant() {
        return serie.getExercices().get(indice);
    }

    /** Position de l'exercice courant, à partir de 1. */
    public int getNumeroExercice() {
        return indice + 1;
    }

    public int getNombreExercices() {
        return serie.getExercices().size();
    }

    public int getPointsObtenus() {
        return pointsObtenus;
    }

    public boolean estDernierExercice() {
        return indice == getNombreExercices() - 1;
    }

    /**
     * Corrige l'exercice courant. On ne peut répondre qu'une fois par exercice :
     * une deuxième réponse est ignorée et compte comme fausse.
     *
     * @return vrai si la réponse est juste
     */
    public boolean repondre(List<String> reponses) {
        if (dejaRepondu) {
            LOG.warn("Exercice {} : deuxième réponse ignorée", getNumeroExercice());
            return false;
        }
        dejaRepondu = true;
        boolean juste = getExerciceCourant().verifier(reponses);
        if (juste) {
            pointsObtenus += getExerciceCourant().getPoints();
        }
        LOG.debug("Exercice {}, réponses {} : {}", getNumeroExercice(), reponses, juste ? "juste" : "faux");
        return juste;
    }

    /**
     * Le joueur ne répond pas : l'exercice compte comme raté (0 point), puis on peut passer au suivant.
     * Sans effet si l'exercice a déjà reçu une réponse.
     */
    public void sauter() {
        if (dejaRepondu) {
            return;
        }
        dejaRepondu = true;
        LOG.debug("Exercice {} passé sans réponse", getNumeroExercice());
    }

    /** @return faux (et rien ne change) si l'exercice courant n'a pas reçu de réponse, ou si c'était le dernier */
    public boolean passerAuSuivant() {
        if (!dejaRepondu || estDernierExercice()) {
            LOG.warn("Impossible de passer à l'exercice suivant");
            return false;
        }
        indice++;
        dejaRepondu = false;
        return true;
    }

    /** Vrai quand le dernier exercice a reçu une réponse : on peut alors appeler terminer(). */
    public boolean estTerminee() {
        return dejaRepondu && estDernierExercice();
    }

    /** Le score final. Les exercices pas encore faits comptent pour 0 point. */
    public Resultat terminer() {
        int pointsMax = serie.getPointsMax();
        LOG.info("Fin de « {} » : {}/{}", serie.getTitre(), pointsObtenus, pointsMax);
        return new Resultat(pointsObtenus, pointsMax, serie.getSeuilReussite());
    }
}
