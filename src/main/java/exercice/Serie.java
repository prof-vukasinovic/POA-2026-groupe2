package exercice;

import java.util.ArrayList;
import java.util.List;

/**
 * Une suite d'exercices que l'on joue d'un bout à l'autre : un niveau ou un quiz.
 * Le moteur (Partie) et l'écran de jeu ne connaissent que cette classe.
 * Elle garde ce que les niveaux et les quiz ont en commun ; seul le titre s'écrit différemment.
 */
public abstract class Serie {

    private final String notion;
    private final String cours;
    private final int seuilReussite;
    private final List<Exercice> exercices;

    protected Serie(String notion, String cours, int seuilReussite, List<Exercice> exercices) {
        this.notion = notion;
        this.cours = cours;
        this.seuilReussite = seuilReussite;
        // Copie : modifier la liste donnée au constructeur ne change pas la série.
        this.exercices = new ArrayList<>(exercices);
    }

    /** Ce qui s'affiche en haut de l'écran de jeu, par exemple « Niveau 1 : print ». */
    public abstract String getTitre();

    /** La notion travaillée, par exemple « Les variables int ». */
    public String getNotion() {
        return notion;
    }

    /** Le rappel de cours affiché pendant les exercices. */
    public String getCours() {
        return cours;
    }

    /** Pourcentage de points à atteindre pour réussir. */
    public int getSeuilReussite() {
        return seuilReussite;
    }

    /** Une copie : on ne peut pas ajouter ou retirer d'exercice de l'extérieur. */
    public List<Exercice> getExercices() {
        return new ArrayList<>(exercices);
    }

    public int getPointsMax() {
        return Exercice.totalPoints(exercices);
    }

    /** Le seuil est un pourcentage, il y a au moins un exercice, et chaque exercice est cohérent. */
    public boolean estCoherent() {
        if (seuilReussite < 0 || seuilReussite > 100 || exercices.isEmpty()) {
            return false;
        }
        for (Exercice exercice : exercices) {
            if (!exercice.estCoherent()) {
                return false;
            }
        }
        return true;
    }
}
