package niveau;

import exercice.Exercice;
import exercice.Serie;

import java.util.List;

/**
 * Un niveau introduit une notion (print, int, if...) puis la fait pratiquer,
 * de préférence avec des textes à trous et des corrections d'erreur.
 * Les QCM servent plutôt aux quiz de révision.
 */
public class Niveau extends Serie {

    /** Les niveaux sont numérotés 1, 2, 3... : le numéro décide de l'ordre de déblocage. */
    private final int numero;

    public Niveau(int numero, String notion, String cours, int seuilReussite, List<Exercice> exercices) {
        super(notion, cours, seuilReussite, exercices);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String getTitre() {
        return "Niveau " + numero + " : " + this.getNotion();
    }
}