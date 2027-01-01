package exercice;

/**
 * Permet de comparer deux bouts de code Java sans tenir compte des espaces inutiles.
 * "int x=5;" et "int  x = 5 ;" sont équivalents, mais pas "intx=5;".
 * Les commentaires sont ignorés : ils ne changent pas ce que fait le programme.
 * Le contenu des chaînes et des caractères littéraux n'est jamais modifié.
 */
public final class NormaliseurCode {

    private NormaliseurCode() {
    }

    public static boolean equivalents(String a, String b) {
        return normaliser(a).equals(normaliser(b));
    }

    public static String normaliser(String code) {
        StringBuilder resultat = new StringBuilder();
        boolean espaceEnAttente = false;
        int i = 0;
        while (i < code.length()) {
            char c = code.charAt(i);
            int finCommentaire = finCommentaire(code, i);
            if (finCommentaire > i) {
                // Un commentaire sépare les mots, comme un espace.
                espaceEnAttente = true;
                i = finCommentaire;
                continue;
            }
            if (Character.isWhitespace(c)) {
                espaceEnAttente = true;
                i++;
                continue;
            }
            if (espaceEnAttente && espaceNecessaire(resultat, c)) {
                resultat.append(' ');
            }
            espaceEnAttente = false;
            if (c == '"' || c == '\'') {
                int fin = finLitteral(code, i);
                resultat.append(code, i, fin);
                i = fin;
            } else {
                resultat.append(c);
                i++;
            }
        }
        return resultat.toString();
    }

    /** Indice juste après le commentaire qui commence à debut, ou debut s'il n'y en a pas. */
    private static int finCommentaire(String code, int debut) {
        if (code.startsWith("//", debut)) {
            int fin = code.indexOf('\n', debut);
            return fin < 0 ? code.length() : fin;
        }
        if (code.startsWith("/*", debut)) {
            int fin = code.indexOf("*/", debut + 2);
            return fin < 0 ? code.length() : fin + 2;
        }
        return debut;
    }

    /** Un espace compte s'il sépare deux mots ("int x") ou deux opérateurs ("+ +" n'est pas "++"). */
    private static boolean espaceNecessaire(StringBuilder avant, char suivant) {
        if (avant.length() == 0) {
            return false;
        }
        char precedent = avant.charAt(avant.length() - 1);
        boolean deuxMots = Character.isJavaIdentifierPart(precedent) && Character.isJavaIdentifierPart(suivant);
        return deuxMots || (estOperateur(precedent) && estOperateur(suivant));
    }

    private static boolean estOperateur(char c) {
        return "+-*/%=<>!&|^".indexOf(c) >= 0;
    }

    /** Indice juste après le littéral qui commence à debut (fin du texte s'il n'est pas fermé). */
    private static int finLitteral(String code, int debut) {
        char delimiteur = code.charAt(debut);
        for (int i = debut + 1; i < code.length(); i++) {
            if (code.charAt(i) == '\\') {
                i++;
            } else if (code.charAt(i) == delimiteur) {
                return i + 1;
            }
        }
        return code.length();
    }
}
