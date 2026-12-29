package exercice;

import java.util.List;

/** Question à choix multiples, avec une seule bonne réponse. */
public class Qcm extends Exercice {

    private final List<String> options;
    private final int bonneReponse;

    /** @param bonneReponse numéro de la bonne option, à partir de 1 */
    public Qcm(String enonce, String explication, int points, List<String> options, int bonneReponse) {
        super(enonce, explication, points);
        this.options = List.copyOf(options);
        this.bonneReponse = bonneReponse;
    }

    public List<String> getOptions() {
        return options;
    }

    /** Numéro de la bonne option, à partir de 1. */
    public int getBonneReponse() {
        return bonneReponse;
    }

    /** Au moins deux options, toutes remplies et différentes, et la bonne réponse est l'une d'elles. */
    @Override
    public boolean estCoherent() {
        return super.estCoherent() && options.size() >= 2 && bonneReponse >= 1 && bonneReponse <= options.size()
                && options.stream().noneMatch(String::isBlank)
                && options.stream().distinct().count() == options.size();
    }

    @Override
    public boolean verifier(List<String> reponses) {
        return reponses.size() == 1 && reponses.get(0).trim().equals(String.valueOf(bonneReponse));
    }
}
