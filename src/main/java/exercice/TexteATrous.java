package exercice;

import java.util.List;

/** Code Java dont certains morceaux sont remplacés par des trous. */
public class TexteATrous extends Exercice {

    public static final String TROU = "___";

    private final String code;
    private final List<String> solutions;

    public TexteATrous(String enonce, String explication, int points, String code, List<String> solutions) {
        super(enonce, explication, points);
        this.code = code;
        this.solutions = List.copyOf(solutions);
    }

    /** Le code à afficher, où chaque trou est représenté par {@link #TROU}. */
    public String getCode() {
        return code;
    }

    /** La solution de chaque trou, dans l'ordre. */
    public List<String> getSolutions() {
        return solutions;
    }

    public int getNombreTrous() {
        return solutions.size();
    }

    /** Au moins un trou, et autant de solutions (non vides) que de trous. */
    @Override
    public boolean estCoherent() {
        int nbTrous = code.split(TROU, -1).length - 1;
        return super.estCoherent() && nbTrous > 0 && nbTrous == solutions.size()
                && solutions.stream().noneMatch(String::isBlank);
    }

    @Override
    public boolean verifier(List<String> reponses) {
        if (reponses.size() != solutions.size()) {
            return false;
        }
        for (int i = 0; i < solutions.size(); i++) {
            if (!NormaliseurCode.equivalents(solutions.get(i), reponses.get(i))) {
                return false;
            }
        }
        return true;
    }
}
