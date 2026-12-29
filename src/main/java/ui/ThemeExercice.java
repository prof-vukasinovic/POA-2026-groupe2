package ui;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.border.Border;
import java.awt.Color;

/** Les couleurs et les bordures des panneaux d'exercice. Les polices viennent de Style. */
final class ThemeExercice {

    static final Color FOND = Color.WHITE;
    static final Color FOND_CODE = new Color(246, 248, 252);
    static final Color CONTOUR = new Color(208, 215, 228);
    static final Color ACCENT = new Color(47, 99, 224);
    static final Color FOND_CHOIX = new Color(231, 239, 255);
    static final Color FOND_JUSTE = new Color(222, 244, 229);
    static final Color FOND_FAUX = new Color(252, 230, 230);
    static final Color DISCRET = new Color(92, 101, 118);

    private ThemeExercice() {
    }

    /** contour arrondi + marge intérieure. */
    static Border carte(Color contour, int vertical, int horizontal) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(contour, 1, true),
                BorderFactory.createEmptyBorder(vertical, horizontal, vertical, horizontal));
    }

    /** Explications au joueur ce qu'il doit faire. */
    static JLabel consigne(String texte) {
        JLabel consigne = new JLabel(texte);
        consigne.setFont(Style.TEXTE);
        consigne.setForeground(DISCRET);
        return consigne;
    }
}
