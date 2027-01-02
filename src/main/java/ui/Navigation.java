package ui;

import exercice.Serie;
import joueur.Joueur;
import partie.Resultat;

/** Ce que les panneaux peuvent demander à la fenêtre, sans la connaître. */
public interface Navigation {

    /** Affiche l'écran de connexion ; s'il y avait un joueur connecté, il est déconnecté. */
    void afficherConnexion();

    /** Le joueur vient de se connecter ou de créer son compte. */
    void ouvrirSession(Joueur joueur);

    /** Les onglets Niveaux, Quiz et Classement du joueur connecté. */
    void afficherAccueil();

    /** Lance un niveau ou un quiz. */
    void jouer(Serie serie);

    /** Enregistre le score s'il s'agit d'un niveau, puis affiche le résultat. */
    void afficherResultat(Serie serie, Resultat resultat);
}
