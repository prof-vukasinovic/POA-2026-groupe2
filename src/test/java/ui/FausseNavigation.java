package ui;

import exercice.Serie;
import joueur.Joueur;
import partie.Resultat;

/** Remplace la fenêtre dans les tests et retient ce qu'on lui a demandé. */
class FausseNavigation implements Navigation {

    boolean connexionDemandee = false;
    boolean accueilDemande = false;
    Joueur joueurConnecte = null;
    Serie serieJouee = null;
    Resultat resultat = null;

    @Override
    public void afficherConnexion() {
        connexionDemandee = true;
    }

    @Override
    public void ouvrirSession(Joueur joueur) {
        joueurConnecte = joueur;
    }

    @Override
    public void afficherAccueil() {
        accueilDemande = true;
    }

    @Override
    public void jouer(Serie serie) {
        serieJouee = serie;
    }

    @Override
    public void afficherResultat(Serie serie, Resultat resultat) {
        this.resultat = resultat;
    }
}
