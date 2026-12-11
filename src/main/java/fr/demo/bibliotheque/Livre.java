package fr.demo.bibliotheque;

import java.util.Objects;

/**
 * Un livre du catalogue, identifie par son ISBN.
 *
 * @param isbn   identifiant unique du livre
 * @param titre  titre du livre
 * @param auteur auteur du livre
 * @param annee  annee de publication
 */
public record Livre(String isbn, String titre, String auteur, int annee) {

    /**
     * Cree un livre en verifiant ses champs.
     *
     * @param isbn   identifiant unique du livre
     * @param titre  titre du livre
     * @param auteur auteur du livre
     * @param annee  annee de publication
     * @throws NullPointerException     si un champ texte est null
     * @throws IllegalArgumentException si l'annee est negative
     */
    public Livre {
        Objects.requireNonNull(isbn);
        Objects.requireNonNull(titre);
        Objects.requireNonNull(auteur);
        if (annee < 0) {
            throw new IllegalArgumentException("annee negative : " + annee);
        }
    }
}
