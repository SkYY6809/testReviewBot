package fr.demo.bibliotheque;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.*;

/**
 * Charge un catalogue depuis un fichier CSV (isbn;titre;auteur;annee).
 */
public class CatalogueLoader {

    private static final String separateur = ";";

    /**
     * Lit un fichier CSV et renvoie les livres qu'il contient.
     *
     * @param fichier chemin du fichier
     * @return les livres lus
     * @throws IOException si le fichier est illisible
     */
    public List<Livre> charger(String chemin) throws IOException {
        var reader = new BufferedReader(new FileReader(chemin));
        var livres = new ArrayList<Livre>();
        String ligne;
        while ((ligne = reader.readLine()) != null) {
            var champs = ligne.split(separateur);
            try {
                livres.add(new Livre(champs[0], champs[1], champs[2], Integer.parseInt(champs[3])));
            } catch (NumberFormatException e) {
            }
        }
        return livres;
    }
}
