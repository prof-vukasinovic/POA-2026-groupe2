package ui;

import java.util.Set;

/**
 * Coloration syntaxique d'une ligne de Java, au format HTML que les composants Swing savent afficher.
 * Volontairement simple : mots-clés, textes, nombres et commentaires de fin de ligne.
 */
final class ColorationJava {

    private static final Set<String> MOTS_CLES = Set.of(
            "boolean", "break", "byte", "case", "char", "class", "continue", "default", "do", "double",
            "else", "false", "final", "float", "for", "if", "int", "long", "new", "null", "private",
            "public", "return", "short", "static", "switch", "this", "true", "void", "while", "String", "var");

    private static final String MOT_CLE = "#7b2fa8";
    private static final String TEXTE = "#1c7a3e";
    private static final String NOMBRE = "#b4530a";
    private static final String COMMENTAIRE = "#6b7280";

    private ColorationJava() {
    }

    static String html(String ligne) {
        return html(ligne, 0, ligne.length());
    }

    /**
     * Le morceau [debut, fin[ de la ligne, coloré d'après la ligne entière :
     * un texte entre guillemets coupé par un trou garde ainsi sa couleur des deux côtés.
     */
    static String html(String ligne, int debut, int fin) {
        if (debut >= fin) {
            return "";
        }
        String[] couleurs = couleurs(ligne);
        StringBuilder html = new StringBuilder("<html><nobr>");
        for (int i = debut; i < fin; i++) {
            if (i == debut || !egales(couleurs[i], couleurs[i - 1])) {
                if (i > debut && couleurs[i - 1] != null) {
                    html.append("</font>");
                }
                if (couleurs[i] != null) {
                    html.append("<font color='").append(couleurs[i]).append("'>");
                }
            }
            html.append(echapper(ligne.charAt(i)));
        }
        if (couleurs[fin - 1] != null) {
            html.append("</font>");
        }
        return html.append("</nobr></html>").toString();
    }

    /** La couleur de chaque caractère de la ligne (null : couleur normale). */
    private static String[] couleurs(String ligne) {
        String[] couleurs = new String[ligne.length()];
        int i = 0;
        while (i < ligne.length()) {
            char c = ligne.charAt(i);
            int fin = i + 1;
            String couleur = null;
            if (ligne.startsWith("//", i)) {
                fin = ligne.length();
                couleur = COMMENTAIRE;
            } else if (c == '"' || c == '\'') {
                while (fin < ligne.length() && ligne.charAt(fin) != c) {
                    fin += ligne.charAt(fin) == '\\' ? 2 : 1;
                }
                fin = Math.min(fin + 1, ligne.length());
                couleur = TEXTE;
            } else if (Character.isJavaIdentifierStart(c)) {
                while (fin < ligne.length() && Character.isJavaIdentifierPart(ligne.charAt(fin))) {
                    fin++;
                }
                couleur = MOTS_CLES.contains(ligne.substring(i, fin)) ? MOT_CLE : null;
            } else if (Character.isDigit(c)) {
                while (fin < ligne.length() && Character.isLetterOrDigit(ligne.charAt(fin))) {
                    fin++;
                }
                couleur = NOMBRE;
            }
            while (i < fin) {
                couleurs[i++] = couleur;
            }
        }
        return couleurs;
    }

    private static boolean egales(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    /** Les espaces deviennent insécables pour garder l'indentation. */
    private static String echapper(char c) {
        switch (c) {
            case '<':
                return "&lt;";
            case '>':
                return "&gt;";
            case '&':
                return "&amp;";
            case ' ':
                return "&nbsp;";
            case '\t':
                return "&nbsp;&nbsp;&nbsp;&nbsp;";
            default:
                return String.valueOf(c);
        }
    }
}
