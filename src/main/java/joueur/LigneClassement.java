package joueur;

/** Une ligne du tableau de classement. */
public class LigneClassement {

    private final int rang;
    private final String pseudo;
    private final int score;
    private final int niveauxReussis;

    public LigneClassement(int rang, String pseudo, int score, int niveauxReussis) {
        this.rang = rang;
        this.pseudo = pseudo;
        this.score = score;
        this.niveauxReussis = niveauxReussis;
    }

    public int getRang() {
        return rang;
    }

    public String getPseudo() {
        return pseudo;
    }

    public int getScore() {
        return score;
    }

    public int getNiveauxReussis() {
        return niveauxReussis;
    }
}
