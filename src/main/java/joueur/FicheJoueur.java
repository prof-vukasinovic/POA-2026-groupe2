package joueur;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Jackson a besoin d'un constructeur sans paramètre; d'un getter et d'un setter par champ :
 * il crée une fiche vide, puis appelle setPseudo(...), setMotDePasse(...), etc.
 * Joueur, lui, garde ses règles (meilleur score, invité...) : c'est pour ça qu'on ne donne pas directement un Joueur à Jackson.
 */
public class FicheJoueur {

    private String pseudo;
    private String motDePasse;
    private Map<Integer, Integer> meilleursPoints = new TreeMap<>();
    private List<Integer> niveauxReussis = new ArrayList<>();

    // Utilisé par Jackson à la lecture. 
    public FicheJoueur() {
    }

    // Recopie un joueur avant de l'écrire.
    FicheJoueur(Joueur joueur) {
        this.pseudo = joueur.getPseudo();
        this.motDePasse = joueur.getMotDePasse();
        this.meilleursPoints = new TreeMap<>(joueur.getMeilleursPoints());
        this.niveauxReussis = new ArrayList<>(joueur.getNiveauxReussis());
    }

    // Recrée le joueur décrit par la fiche. La fiche doit être valide (voir estValide).
    Joueur versJoueur() {
        Joueur joueur = new Joueur(pseudo, motDePasse);
        for (Map.Entry<Integer, Integer> score : meilleursPoints.entrySet()) {
            joueur.enregistrer(score.getKey(), score.getValue(), false);
        }
        for (int niveau : niveauxReussis) {
            joueur.enregistrer(niveau, 0, true);
        }
        return joueur;
    }

    //Le fichier a pu être modifié à la main : on vérifie la fiche avant de s'en servir.
    boolean estValide() {
        if (pseudo == null || !pseudo.matches("[A-Za-z0-9_]{3,20}") || motDePasse == null
                || meilleursPoints == null || niveauxReussis == null) {
            return false;
        }
        for (Map.Entry<Integer, Integer> score : meilleursPoints.entrySet()) {
            if (score.getKey() == null || score.getValue() == null
                    || score.getKey() < 1 || score.getValue() < 0) {
                return false;
            }
        }
        for (Integer niveau : niveauxReussis) {
            if (niveau == null || niveau < 1) {
                return false;
            }
        }
        return true;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Map<Integer, Integer> getMeilleursPoints() {
        return meilleursPoints;
    }

    public void setMeilleursPoints(Map<Integer, Integer> meilleursPoints) {
        this.meilleursPoints = meilleursPoints;
    }

    public List<Integer> getNiveauxReussis() {
        return niveauxReussis;
    }

    public void setNiveauxReussis(List<Integer> niveauxReussis) {
        this.niveauxReussis = niveauxReussis;
    }
}
