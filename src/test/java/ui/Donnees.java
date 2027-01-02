package ui;

import cours.Cours;
import cours.Section;
import exercice.Exercice;
import exercice.Qcm;
import joueur.DepotJoueurs;
import joueur.GestionComptes;
import niveau.Niveau;
import quiz.Quiz;

import java.nio.file.Path;
import java.util.List;

/** Niveaux, quiz et comptes minimaux pour les tests des panneaux. */
final class Donnees {

    private Donnees() {
    }

    static Exercice exercice(int points) {
        return new Exercice("?", "!", points) {
            @Override
            public boolean verifier(List<String> reponses) {
                return true;
            }
        };
    }

    static Niveau niveau(int numero) {
        return new Niveau(numero, "notion " + numero, "...", 60, List.of(exercice(2), exercice(3)));
    }

    static Quiz quiz(String notion) {
        return new Quiz(notion, "...", List.of(new Qcm("?", "!", 1, List.of("a", "b"), 1)));
    }

    static Cours cours(String notion) {
        return new Cours(notion, List.of(new Section("titre", "explication", "int x = 1;")));
    }

    /** Les comptes sont écrits dans le dossier temporaire du test. */
    static GestionComptes comptes(Path dossier) {
        DepotJoueurs depot = new DepotJoueurs(dossier.resolve("joueurs.json"));
        return new GestionComptes(depot, depot.charger());
    }
}
