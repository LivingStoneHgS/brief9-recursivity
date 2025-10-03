package exo3;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ExplorerParser {
    public static void main(String[] args) {
        // Partie 1 : exploration des fichiers
        System.out.println("ExplorerParser main running.");
        File startDir = new File("src/main/java/exo3/foo");
        List<File> htmlFiles = null; // à vous d'utiliser listHtmlFiles(..)

        // Partie 2 : parsing des fichiers
        for (File f : htmlFiles) {
            System.out.println(f.getPath());
            try {
                String content = new String(Files.readAllBytes(Paths.get(f.getPath())));
                parseHtml(content /* vos paramètres supplémentaires ici */);
                System.out.println("  -> HTML structure OK");
            } catch (Exception e) {
                System.out.println("  -> Error: " + e.getMessage());
            }
        }
    }

    // Recursive function to list all .html files in a folder and its subfolders
    public static void listHtmlFiles(/* à vous de passer le(s) bon(s) paramètre(s) */) {
        /* VOTRE CODE ICI
        *
        * Pourront vous être utiles :
        * - file.isDirectory() qui retourne true si file est un dossier
        * - file.isFile() qui retourne true si file est un fichier
        * - file.getName() qui retourne le nom du fichier (avec son extension)
        * - file.getPath() qui retourne le chemin complet du fichier
        * - string.endsWith(".html") qui retourne true si la chaîne de caractères se termine par ".html"
        * - folder.listFiles() qui retourne la liste des fichiers et dossiers dans folder
        * */
    }

    private static void parseHtml(String content /* Vos paramètres supplémentaires ici */) throws Exception {
        /* VOTRE CODE ICI
        * C'est à vous de définir les bons paramètres et le bon type de retour
        * */
    }

    // Retourne le tableau [nom-du-tag, position-du-tag, type-de-tag] du premier tag trouvé dans content à partir de pos, ou null si aucun trouvé.
    // - nom-du-tag est le nom du tag sans les chevrons ni les attributs
    // - position-du-tag est la position juste après le tag (à partir de laquelle il faudra continuer à parser)
    // - type-de-tag est "self-closing", "opening" ou "closing"
    private static String[] getNextTag(String content, int pos) {
        int open = content.indexOf('<', pos);
        if (open == -1) return null; // No more tags
        int close = content.indexOf('>', open);
        if (close == -1) return null; // Malformed tag
        String tagContent = content.substring(open + 1, close).trim();

        // Ignore les tags vides, les commentaires, les doctype et les tags auto-fermants
        if (tagContent.length() == 0 // empty tag
                || tagContent.startsWith("!") // comment or doctype
                || tagContent.endsWith("/")) // self-closing tag
        {
            System.out.println("Skipping tag: <" + tagContent + ">");
            return new String[]{
                    null,
                    String.valueOf(close + 1),
                    "self-closing" };
        } else if (tagContent.startsWith("/")) { // closing tag
            return new String[]{
                    tagContent.substring(1).split("\\s")[0], // split on space to ignore attributes
                    String.valueOf(close + 1),
                    "closing"};
        } else { // opening tag
            return new String[]{
                    tagContent.split("\\s")[0], // split on space to ignore attributes
                    String.valueOf(close + 1),
                    "opening"};
        }
    }

}