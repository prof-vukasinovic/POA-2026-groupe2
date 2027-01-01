package exercice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Les lignes d'un programme sont mélangées : il faut les remettre dans l'ordre. */
public class OrdreLignes extends Exercice {

    private final List<String> lignes;

    /** @param lignes les lignes dans le bon ordre */
    public OrdreLignes(String enonce, String explication, int points, List<String> lignes) {
        super(enonce, explication, points);
        this.lignes = List.copyOf(lignes);
    }

    /** Les lignes dans le bon ordre. */
    public List<String> getLignes() {
        return lignes;
    }

    /** Toujours le même mélange pour un même exercice, et jamais déjà dans le bon ordre. */
    public List<String> getLignesMelangees() {
        List<String> melange = new ArrayList<>(lignes);
        Collections.shuffle(melange, new Random(lignes.hashCode()));
        // Si le hasard redonne la solution, on décale d'un cran jusqu'à obtenir un autre ordre.
        for (int i = 0; i < melange.size() && verifier(melange); i++) {
            Collections.rotate(melange, 1);
        }
        return melange;
    }

    /** Il faut au moins deux lignes différentes, sinon il n'y a rien à ordonner. */
    @Override
    public boolean estCoherent() {
        return super.estCoherent() && lignes.stream().map(NormaliseurCode::normaliser).distinct().count() >= 2;
    }

    /** Deux lignes identiques (deux accolades fermantes) sont interchangeables. */
    @Override
    public boolean verifier(List<String> reponses) {
        if (reponses.size() != lignes.size()) {
            return false;
        }
        for (int i = 0; i < lignes.size(); i++) {
            if (!NormaliseurCode.equivalents(lignes.get(i), reponses.get(i))) {
                return false;
            }
        }
        return true;
    }
}
