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
        if (notion == null || notion.isBlank()) {
            return false;
        }
        if (sections.isEmpty()) {
            return false;
        }
        for (int i = 0; i < sections.size(); i++) {
            if (sections.get(i) == null) {
                return false;
            }
        }
        return true;
    }
}