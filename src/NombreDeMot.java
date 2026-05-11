import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class NombreDeMot {
    public static void main(String[] args) {
        // Variable pour stocker le cumul total des mots
        int totalMots = 0;

        try {
            // On indique le fichier à lire
            File monFichier = new File("texte.txt");
            Scanner lecteur = new Scanner(monFichier);

            // On lit le fichier ligne par ligne tant qu'il y en a une
            while (lecteur.hasNextLine()) {
                String ligne = lecteur.nextLine();

                // On vérifie que la ligne n'est pas vide avant de compter
                if (ligne.length() > 0) {
                    // On découpe la ligne en un tableau dès qu'on voit un espace
                    String[] tableauMots = ligne.split(" ");

                    // On récupère le nombre de mots dans cette ligne
                    int nombreMotsLigne = tableauMots.length;

                    // On additionne au total général
                    totalMots = totalMots + nombreMotsLigne;
                }
            }

            // Fermeture du lecteur
            lecteur.close();

            // Affichage du résultat final
            System.out.println("Le nombre total de mots est : " + totalMots);

        } catch (FileNotFoundException e) {
            // Message si le fichier texte.txt n'existe pas dans le dossier
            System.out.println("Erreur : Le fichier texte.txt est introuvable.");
        }
    }
}