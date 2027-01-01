package exercice;

import java.util.List;

/**
 * Un exercice, quel que soit son type. Le moteur ne connaît que cette classe :
 * ajouter un type d'exercice ne doit pas obliger à modifier le moteur.
 * Un exercice ne sait pas s'afficher : c'est le rôle des panneaux du package ui.
 * Un exercice mal écrit (par exemple un QCM sans bonne réponse) est quand même créé :
 * c'est estCoherent() qui le détecte, et ContenuNiveauxTest vérifie tous les vrais exercices.
 */
public abstract class Exercice {

    private final String enonce;
    private final String explication;
    private final int points;

    protected Exercice(String enonce, String explication, int points) {
        this.enonce = enonce;
        this.explication = explication;
        this.points = points;
    }

    public String getEnonce() {
        return enonce;
    }

    public String getExplication() {
        return explication;
    }

    public int getPoints() {
        return points;
    }

    /** Vrai si l'exercice est bien construit. Chaque type d'exercice ajoute ses propres vérifications. */
    public boolean estCoherent() {
        return enonce != null && !enonce.isBlank()
                && explication != null && !explication.isBlank()
                && points > 0;
    }

    /** @param reponses les réponses du joueur, dans l'ordre défini par chaque type d'exercice */
    public abstract boolean verifier(List<String> reponses);

    /** Somme des points d'une liste d'exercices : le score maximal d'un niveau ou d'un quiz. */
    public static int totalPoints(List<Exercice> exercices) {
        int total = 0;
        for (Exercice exercice : exercices) {
            total += exercice.getPoints();
        }
        return total;
    }
}
