package joueur;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DepotJoueursTest {

    /** JUnit crée un dossier vide pour chaque test, puis l'efface : le vrai fichier n'est jamais touché. */
    @TempDir
    Path dossier;

    @Test
    void sansFichierIlNyAAucunJoueur() {
        assertTrue(new DepotJoueurs(dossier.resolve("absent.json")).charger().isEmpty());
    }

    @Test
    void relitCeQuIlAEcrit() {
        Joueur alice = new Joueur("alice", "secret;123");
        alice.enregistrer(1, 5, true);
        alice.enregistrer(2, 3, false);
        Joueur bob = new Joueur("bob", "motdepasse");
        DepotJoueurs depot = new DepotJoueurs(dossier.resolve("sous-dossier").resolve("joueurs.json"));

        assertTrue(depot.sauvegarder(List.of(alice, bob)));
        List<Joueur> relus = depot.charger();

        assertEquals(2, relus.size());
        Joueur alice2 = relus.get(0);
        assertEquals("alice", alice2.getPseudo());
        assertTrue(alice2.verifierMotDePasse("secret;123"));
        assertEquals(5, alice2.getMeilleurScore(1));
        assertEquals(3, alice2.getMeilleurScore(2));
        assertTrue(alice2.aReussi(1));
        assertFalse(alice2.aReussi(2));
        assertEquals(0, relus.get(1).getScoreTotal());
    }

    @Test
    void leFichierEstDuJsonLisible() throws IOException {
        Joueur alice = new Joueur("alice", "secret123");
        alice.enregistrer(1, 5, true);
        Path fichier = dossier.resolve("joueurs.json");
        new DepotJoueurs(fichier).sauvegarder(List.of(alice));

        String texte = Files.readString(fichier, StandardCharsets.UTF_8);
        assertTrue(texte.trim().startsWith("["));
        assertTrue(texte.contains("\"pseudo\" : \"alice\""));
        assertTrue(texte.contains("\"motDePasse\" : \"secret123\""));
        assertTrue(texte.contains("\"1\" : 5"));
    }

    @Test
    void litUnFichierEcritALaMain() throws IOException {
        Path fichier = dossier.resolve("joueurs.json");
        Files.writeString(fichier, "[\n"
                + "{ \"pseudo\": \"chloe\", \"motDePasse\": \"abcdef\",\n"
                + "\"meilleursPoints\": { \"1\": 4 }, \"niveauxReussis\": [1] }\n"
                + "]\n", StandardCharsets.UTF_8);

        List<Joueur> relus = new DepotJoueurs(fichier).charger();

        assertEquals(1, relus.size());
        assertEquals(4, relus.get(0).getMeilleurScore(1));
        assertTrue(relus.get(0).estDebloque(2));
    }

    @Test
    void ignoreUneFicheAbimeeSansPerdreLesAutres() throws IOException {
        Path fichier = dossier.resolve("joueurs.json");
        Files.writeString(fichier, "[\n"
                + "{ \"pseudo\": \"alice\", \"motDePasse\": \"secret123\" },\n"
                + "{ \"pseudo\": \"x\", \"motDePasse\": \"pseudo trop court\" },\n"
                + "{ \"pseudo\": \"bob\", \"motDePasse\": \"abcdef\", \"meilleursPoints\": { \"1\": -3 } },\n"
                + "null,\n"
                + "{ \"pseudo\": \"chloe\", \"motDePasse\": \"secret123\" }\n"
                + "]\n", StandardCharsets.UTF_8);

        List<Joueur> relus = new DepotJoueurs(fichier).charger();

        assertEquals(2, relus.size());
        assertEquals("chloe", relus.get(1).getPseudo());
    }

    @Test
    void unFichierQuiNEstPasDuJsonDonneNull() throws IOException {
        Path fichier = dossier.resolve("joueurs.json");
        // L'ancien format texte : Jackson refuse de le lire.
        Files.writeString(fichier, "alice;secret123;1:5;1", StandardCharsets.UTF_8);
        assertNull(new DepotJoueurs(fichier).charger());
    }

    @Test
    void unFichierIllisibleDonneNull() {
        // Un dossier n'est pas un fichier : la lecture échoue.
        assertNull(new DepotJoueurs(dossier).charger());
    }

    @Test
    void uneEcritureImpossibleRenvoieFaux() {
        assertFalse(new DepotJoueurs(dossier).sauvegarder(List.of()));
    }
}
