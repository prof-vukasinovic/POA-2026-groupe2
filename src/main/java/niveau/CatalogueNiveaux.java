/**
 * Les niveaux (une Serie numérotée) et leur catalogue.
 * Un niveau ne contient que des textes à trous et des corrections d'erreur.
 */
package niveau;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/** Tous les niveaux du jeu, numérotés 1, 2, 3... sans trou ni doublon. */
public class CatalogueNiveaux {

    private static final Logger LOG = LogManager.getLogger(CatalogueNiveaux.class);

    private final List<Niveau> niveaux = new ArrayList<>();

    /**
     * @return faux (et le niveau n'est pas ajouté) si son numéro n'est pas celui qui suit
     *         le dernier niveau ajouté, ou si un de ses exercices est mal construit
     */
    public boolean ajouter(Niveau niveau) {
        int numeroAttendu = niveaux.size() + 1;
        if (niveau.getNumero() != numeroAttendu) {
            LOG.error("Niveau {} refusé : le niveau {} était attendu", niveau.getNumero(), numeroAttendu);
            return false;
        }
        if (!niveau.estCoherent()) {
            LOG.error("Niveau {} refusé : il est vide, ou un de ses exercices est incohérent", niveau.getNumero());
            return false;
        }
        niveaux.add(niveau);
        LOG.debug("Niveau {} ajouté ({}), {} exercice(s)",
                niveau.getNumero(), niveau.getNotion(), niveau.getExercices().size());
        return true;
    }

    public List<Niveau> getNiveaux() {
        return new ArrayList<>(niveaux);
    }
}