import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Plus tard, Main chargera les joueurs, les cours, niveaux et quiz et les donnera à la fenêtre.
 */
public final class Main {

    private static final Logger LOG = LogManager.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) {
        LOG.info("Démarrage");
    }
}
