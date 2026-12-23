package joueur;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/**
 * Trie les joueurs : le plus de points d'abord, puis le plus de niveaux réussis, puis par pseudo.
 */
public final class Classement {

    private Classement() {
    }

    public static List<LigneClassement> calculer(Collection<Joueur> joueurs) {
        List<Joueur> tries = new ArrayList<>(joueurs);
        tries.sort(new OrdreClassement());

        List<LigneClassement> lignes = new ArrayList<>();
        for (int i = 0; i < tries.size(); i++) {
            Joueur joueur = tries.get(i);
            int rang = i + 1;
            if (i > 0 && memePlace(joueur, tries.get(i - 1))) {
                rang = lignes.get(i - 1).getRang();
            }
            lignes.add(new LigneClassement(rang, joueur.getPseudo(),
                    joueur.getScoreTotal(), joueur.getNombreNiveauxReussis()));
        }
        return lignes;
    }

    private static boolean memePlace(Joueur a, Joueur b) {
        return a.getScoreTotal() == b.getScoreTotal()
                && a.getNombreNiveauxReussis() == b.getNombreNiveauxReussis();
    }

    private static class OrdreClassement implements Comparator<Joueur> {
        @Override
        public int compare(Joueur a, Joueur b) {
            if (a.getScoreTotal() != b.getScoreTotal()) {
                return Integer.compare(b.getScoreTotal(), a.getScoreTotal());
            }
            if (a.getNombreNiveauxReussis() != b.getNombreNiveauxReussis()) {
                return Integer.compare(b.getNombreNiveauxReussis(), a.getNombreNiveauxReussis());
            }
            return a.getPseudo().compareToIgnoreCase(b.getPseudo());
        }
    }
}
