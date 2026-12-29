package ui;

import javax.swing.BorderFactory;
import javax.swing.JTextArea;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

/** Polices, couleurs et marges communes à tous les panneaux. */
public final class Style {

    public static final Font TITRE = new Font(Font.SANS_SERIF, Font.BOLD, 24);
    public static final Font TEXTE = new Font(Font.SANS_SERIF, Font.PLAIN, 15);
    public static final Font CODE = new Font(Font.MONOSPACED, Font.PLAIN, 15);
    public static final Color JUSTE = new Color(0, 110, 50);
    public static final Color FAUX = new Color(180, 30, 30);

    private Style() {
    }

    public static Border marge(int taille) {
        return BorderFactory.createEmptyBorder(taille, taille, taille, taille);
    }

    /** Un texte non modifiable qui revient à la ligne tout seul (un JLabel ne le fait pas). */
    public static JTextArea texte(String contenu) {
        JTextArea zone = new JTextArea(contenu);
        zone.setFont(TEXTE);
        zone.setEditable(false);
        zone.setFocusable(false);
        zone.setOpaque(false);
        zone.setLineWrap(true);
        zone.setWrapStyleWord(true);
        return zone;
    }
}
