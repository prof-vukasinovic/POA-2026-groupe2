package exercice;

import java.util.List;

/** On lit un programme et on écrit ce qu'il affiche. */
public class PredictionSortie extends Exercice {

    private final String code;
    private final String sortie;

    /** @param sortie ce que le programme affiche, les lignes séparées par \n */
    public PredictionSortie(String enonce, String explication, int points, String code, String sortie) {
        super(enonce, explication, points);
        this.code = code;
        this.sortie = sortie;
    }

    public String getCode() {
        return code;
    }

    public String getSortie() {
        return sortie;
    }

    @Override
    public boolean estCoherent() {
        return super.estCoherent() && !code.isBlank() && !sortie.isBlank();
    }

    @Override
    public boolean verifier(List<String> reponses) {
        return reponses.size() == 1 && nettoyer(reponses.get(0)).equals(nettoyer(sortie));
    }

    /**
     * Majuscules et espaces du début comptent, comme à l'écran ;
     * les espaces en fin de ligne et les lignes vides à la fin ne comptent pas.
     */
    private static String nettoyer(String texte) {
        return texte.replace("\r", "").replaceAll("[ \t]+(?=\n|$)", "").replaceAll("\n+$", "");
    }
}
