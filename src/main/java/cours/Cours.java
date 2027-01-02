package cours;

import java.util.ArrayList;
import java.util.List;

/** Le cours détaillé d'une notion, à lire avant de faire le niveau correspondant. */
public class Cours {

    private final String notion;
    private final List<Section> sections;

    public Cours(String notion, List<Section> sections) {
        this.notion = notion;
        this.sections = new ArrayList<>(sections);
    }

    public String getNotion() {
        return notion;
    }

    public List<Section> getSections() {
        return new ArrayList<>(sections);
    }

    public boolean estCoherent() {
        return !sections.isEmpty();
    }
}