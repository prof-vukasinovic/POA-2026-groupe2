package exercice;

import java.util.List;

/** Code contenant une erreur : il faut trouver la ligne fautive et la réécrire. */
public class CorrectionErreur extends Exercice {

    private final List<String> lignes;
    private final int ligneFautive;
    private final String correction;

    /** @param ligneFautive numéro de la ligne fautive, à partir de 1 */
    public CorrectionErreur(String enonce, String explication, int points,
                            List<String> lignes, int ligneFautive, String correction) {
        super(enonce, explication, points);
        this.lignes = List.copyOf(lignes);
        this.ligneFautive = ligneFautive;
        this.correction = correction;
    }

    public List<String> getLignes() {
        return lignes;
    }

    /** Numéro de la ligne fautive, à partir de 1. */
    public int getLigneFautive() {
        return ligneFautive;
    }

    /** La ligne telle qu'elle devrait être écrite. */
    public String getCorrection() {
        return correction;
    }

    /** La ligne fautive existe, et la correction est remplie et différente de cette ligne. */
    @Override
    public boolean estCoherent() {
        return super.estCoherent() && ligneFautive >= 1 && ligneFautive <= lignes.size()
                && !correction.isBlank()
                && !NormaliseurCode.equivalents(correction, lignes.get(ligneFautive - 1));
    }

    @Override
    public boolean verifier(List<String> reponses) {
        return reponses.size() == 2
                && reponses.get(0).trim().equals(String.valueOf(ligneFautive))
                && NormaliseurCode.equivalents(correction, reponses.get(1));
    }
}
