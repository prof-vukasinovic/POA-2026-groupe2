package joueur;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Enregistre les joueurs dans un fichier JSON : un tableau de fiches (voir FicheJoueur).
 * <pre>
 * [ {
 *   "pseudo" : "alice",
 *   "motDePasse" : "secret123",
 *   "meilleursPoints" : { "1" : 5, "2" : 3 },
 *   "niveauxReussis" : [ 1 ]
 * } ]
 * </pre>
 *
 * try / catch en raison de la lecture/écriture dans fichier
 * écrire dans le log et renvoyer null ou faux our les exceptions
 */
public class DepotJoueurs {

    private static final Logger LOG = LogManager.getLogger(DepotJoueurs.class);

    // INDENT_OUTPUT : une valeur par ligne. 
    private static final ObjectMapper JSON = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    private final Path fichier;

    public DepotJoueurs(Path fichier) {
        this.fichier = fichier;
    }

    // liste des joueurs: vide si le fichier n'existe pas encore; null si le fichier existe mais n'a pas pu être lu ou n'est pas du JSON valide
    public List<Joueur> charger() {
        if (!Files.exists(fichier)) {
            LOG.info("Pas encore de fichier {}, aucun joueur", fichier);
            return new ArrayList<>();
        }
        List<FicheJoueur> fiches;
        try {
            fiches = JSON.readValue(fichier.toFile(), new TypeReference<List<FicheJoueur>>() { });
        } catch (IOException e) {
            LOG.error("Impossible de lire {}", fichier, e);
            return null;
        }
        if (fiches == null) {
            LOG.error("{} ne contient pas de liste de joueurs", fichier);
            return null;
        }
        List<Joueur> joueurs = versJoueurs(fiches);
        LOG.info("{} joueur(s) chargé(s) depuis {}", joueurs.size(), fichier);
        return joueurs;
    }

    // faux si le fichier n'a pas pu être écrit 
    public boolean sauvegarder(Collection<Joueur> joueurs) {
        List<FicheJoueur> fiches = new ArrayList<>();
        for (Joueur joueur : joueurs) {
            fiches.add(new FicheJoueur(joueur));
        }
        try {
            Path dossier = fichier.toAbsolutePath().getParent();
            if (dossier != null) {
                Files.createDirectories(dossier);
            }
            JSON.writeValue(fichier.toFile(), fiches);
        } catch (IOException e) {
            LOG.error("Impossible d'écrire {}", fichier, e);
            return false;
        }
        LOG.debug("{} joueur(s) enregistré(s) dans {}", joueurs.size(), fichier);
        return true;
    }

    // fiches_valide ---> joueurs. 
    static List<Joueur> versJoueurs(List<FicheJoueur> fiches) {
        List<Joueur> joueurs = new ArrayList<>();
        for (int i = 0; i < fiches.size(); i++) {
            FicheJoueur fiche = fiches.get(i);
            if (fiche != null && fiche.estValide()) {
                joueurs.add(fiche.versJoueur());
            } else {
                LOG.warn("Joueur n°{} ignoré : fiche incomplète ou incorrecte", i + 1);
            }
        }
        return joueurs;
    }
}
