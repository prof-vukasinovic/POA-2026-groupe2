package joueur;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Un compte : pseudo, mot de passe et progression.
 * Pour chaque niveau, on garde le meilleur score : rejouer un niveau ne fait jamais baisser le total.
 */
public class Joueur {

    private final String pseudo;
    private final String motDePasse;
    private final Map<Integer, Integer> meilleursPoints = new TreeMap<>();
    private final Set<Integer> niveauxReussis = new TreeSet<>();
    private final boolean invite;

    Joueur(String pseudo, String motDePasse) {
        this(pseudo, motDePasse, false);
    }

    private Joueur(String pseudo, String motDePasse, boolean invite) {
        this.pseudo = pseudo;
        this.motDePasse = motDePasse;
        this.invite = invite;
    }

    /**
     * Un joueur sans compte,
     * il n'apparaît pas au classement et n'a pas de mot de passe.
     */
    static Joueur invite() {
        return new Joueur("Invité", "", true);
    }

    public boolean estInvite() {
        return invite;
    }

    public String getPseudo() {
        return pseudo;
    }

    boolean verifierMotDePasse(String motDePasse) {
        return !invite && this.motDePasse.equals(motDePasse);
    }

    /**
     * Retient le résultat d'un niveau. Un niveau réussi une fois le reste,
     * même si on le rate en le rejouant.
     */
    void enregistrer(int numeroNiveau, int points, boolean reussi) {
        if (points > getMeilleurScore(numeroNiveau)) {
            meilleursPoints.put(numeroNiveau, points);
        }
        if (reussi) {
            niveauxReussis.add(numeroNiveau);
        }
    }

    public boolean aReussi(int numeroNiveau) {
        return niveauxReussis.contains(numeroNiveau);
    }

    public boolean estDebloque(int numeroNiveau) {
        return numeroNiveau == 1 || aReussi(numeroNiveau - 1);
    }

    /** 0 si le niveau n'a jamais été joué */
    public int getMeilleurScore(int numeroNiveau) {
        Integer points = meilleursPoints.get(numeroNiveau);
        return points == null ? 0 : points;
    }

    /** Le score du classement : la somme des meilleurs scores de chaque niveau. */
    public int getScoreTotal() {
        int total = 0;
        for (int points : meilleursPoints.values()) {
            total += points;
        }
        return total;
    }

    public int getNombreNiveauxReussis() {
        return niveauxReussis.size();
    }

    // Accès réservés au DepotJoueurs, qui écrit et relit le fichier.

    String getMotDePasse() {
        return motDePasse;
    }

    Map<Integer, Integer> getMeilleursPoints() {
        return meilleursPoints;
    }

    Set<Integer> getNiveauxReussis() {
        return niveauxReussis;
    }
}
