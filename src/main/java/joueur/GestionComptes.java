package joueur;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Création de comptes, connexion et enregistrement des scores.
 * Ecriture dans le fichier
 */
public class GestionComptes {

    private static final Logger LOG = LogManager.getLogger(GestionComptes.class);

    // Lettres sans accent, chiffres et _ 
    private static final String FORMAT_PSEUDO = "[A-Za-z0-9_]{3,20}";
    public static final int LONGUEUR_MIN_MOT_DE_PASSE = 6;

    private final DepotJoueurs depot;
    // PS : pseudo en minuscules, pour qu'« Alice » et « alice » soient le même compte.
    private final Map<String, Joueur> joueurs = new LinkedHashMap<>();

    // dejaInscrits : les joueurs lus par depot.charger() 
    public GestionComptes(DepotJoueurs depot, List<Joueur> dejaInscrits) {
        this.depot = depot;
        for (Joueur joueur : dejaInscrits) {
            joueurs.put(cle(joueur.getPseudo()), joueur);
        }
    }

    // return la raison du refus, ou une chaîne vide si le compte peut être créé
    public String verifierCreation(String pseudo, String motDePasse) {
        if (!pseudo.matches(FORMAT_PSEUDO)) {
            return "Le pseudo doit faire 3 à 20 caractères : lettres sans accent, chiffres ou _.";
        }
        if (motDePasse.length() < LONGUEUR_MIN_MOT_DE_PASSE) {
            return "Le mot de passe doit faire au moins " + LONGUEUR_MIN_MOT_DE_PASSE + " caractères.";
        }
        if (joueurs.containsKey(cle(pseudo))) {
            return "Le pseudo « " + pseudo + " » est déjà pris.";
        }
        return "";
    }

    // nouveau joueur, ou null si verifierCreation() refuse ou si le fichier n'a pas pu être écrit 
    public Joueur creerCompte(String pseudo, String motDePasse) {
        if (!verifierCreation(pseudo, motDePasse).isEmpty()) {
            return null;
        }
        Joueur joueur = new Joueur(pseudo, motDePasse);
        joueurs.put(cle(pseudo), joueur);
        if (!depot.sauvegarder(joueurs.values())) {
            joueurs.remove(cle(pseudo));
            return null;
        }
        LOG.info("Compte créé : {}", pseudo);
        return joueur;
    }

    //joueur, ou null si le pseudo est inconnu ou le mot de passe faux
    public Joueur connecter(String pseudo, String motDePasse) {
        Joueur joueur = joueurs.get(cle(pseudo));
        if (joueur == null || !joueur.verifierMotDePasse(motDePasse)) {
            LOG.info("Connexion refusée pour {}", pseudo);
            return null;
        }
        LOG.info("Connexion de {}", joueur.getPseudo());
        return joueur;
    }

    // Pour jouer sans compte. L'invité n'est pas ajouté aux joueurs : ni fichier, ni classement.
    public Joueur jouerEnInvite() {
        LOG.info("Partie en invité");
        return Joueur.invite();
    }

    // Retient le résultat d'un niveau et l'écrit dans le fichier (sauf pour un invité).
    public boolean enregistrerScore(Joueur joueur, int numeroNiveau, int points, boolean reussi) {
        joueur.enregistrer(numeroNiveau, points, reussi);
        LOG.debug("{} : niveau {}, {} point(s), {}", joueur.getPseudo(), numeroNiveau, points,
                reussi ? "réussi" : "raté");
        if (joueur.estInvite()) {
            return true;
        }
        return depot.sauvegarder(joueurs.values());
    }

    public boolean supprimerCompte(Joueur joueur, String motDePasse) {
        if (!joueur.verifierMotDePasse(motDePasse)) {
            LOG.info("Suppression refusée pour {} : mauvais mot de passe", joueur.getPseudo());
            return false;
        }
        joueurs.remove(cle(joueur.getPseudo()));
        if (!depot.sauvegarder(joueurs.values())) {
            // Le fichier contient encore le joueur : on le garde aussi en mémoire, pour rester cohérent.
            joueurs.put(cle(joueur.getPseudo()), joueur);
            return false;
        }
        LOG.info("Compte supprimé : {}", joueur.getPseudo());
        return true;
    }

    public List<Joueur> getJoueurs() {
        return new ArrayList<>(joueurs.values());
    }

    private static String cle(String pseudo) {
        return pseudo.toLowerCase(Locale.ROOT);
    }
}
