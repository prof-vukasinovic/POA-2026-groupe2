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
        if (!nouveau.estCoherent()) {
            LOG.error("« {} » refusé : il est vide ou mal construit", nouveau.getNotion());
            return false;
        }
        for (Cours c : cours) {
            if (c.getNotion().equalsIgnoreCase(nouveau.getNotion())) {
                LOG.error("La notion « {} » existe déjà",nouveau.getNotion());
                return true;
            }
        }
        cours.add(nouveau);
        LOG.debug("Cours « {} » ajouté, {} section(s)", nouveau.getNotion(), nouveau.getSections().size());
        return true;
    }

    public List<Cours> getCours() {
        return new ArrayList<>(cours);
    }
}