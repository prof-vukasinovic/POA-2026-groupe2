package cours;

import java.util.Objects;

/**
 * Un morceau de cours : un titre, une explication, et un exemple de code (vide s'il n'y en a pas).
 */
public class Section {

    private final String titre;
    private final String explication;
    private final String exemple;

    public Section(String titre, String explication, String exemple) {
        this.titre = titre;
        this.explication = explication;
        this.exemple = Objects.requireNonNullElse(exemple, "");
    }

    public String getTitre() {
        return titre;
    }

    public String getExplication() {
        return explication;
    }

    public String getExemple() {
        return exemple;
    }

    public boolean aUnExemple() {
        return !exemple.isBlank();
    }
}