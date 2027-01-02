/**
 * Les cours détaillés par notion, affichés dans le premier onglet.
 */
package cours;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/** Tous les cours, dans l'ordre où on conseille de les lire. */
public class CatalogueCours {

    private static final Logger LOG = LogManager.getLogger(CatalogueCours.class);

    private final List<Cours> cours = new ArrayList<>();

    /** @return faux (et rien n'est ajouté) si un cours porte déjà sur cette notion, ou s'il est mal construit */
    public boolean ajouter(Cours nouveau) {
        for (Cours existant : cours) {
            if (existant.getNotion().equalsIgnoreCase(nouveau.getNotion())) {
                LOG.error("Deux cours sur la notion « {} »", nouveau.getNotion());
                return false;
            }
        }
        if (!nouveau.estCoherent()) {
            LOG.error("« {} » refusé : il est vide ou mal construit", nouveau.getNotion());
            return false;
        }
        cours.add(nouveau);
        LOG.debug("Cours « {} » ajouté, {} section(s)", nouveau.getNotion(), nouveau.getSections().size());
        return true;
    }

    public List<Cours> getCours() {
        return new ArrayList<>(cours);
    }
}