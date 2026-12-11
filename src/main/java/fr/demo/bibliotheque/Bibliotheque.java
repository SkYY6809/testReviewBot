package fr.demo.bibliotheque;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Gestion du catalogue, des membres et des emprunts.
 */
public class Bibliotheque {

    /** Nombre maximal d'emprunts simultanes par membre. */
    public static final int MAX_EMPRUNTS = 3;

    private final Map<String, Livre> catalogue = new HashMap<>();
    private final Map<Integer, Membre> membres = new HashMap<>();
    private final List<Emprunt> empruntsEnCours = new ArrayList<>();
    private int compteurOperations;

    /**
     * Ajoute un livre au catalogue.
     *
     * @param livre le livre a ajouter
     */
    public void ajouterLivre(Livre livre) {
        Objects.requireNonNull(livre);
        catalogue.put(livre.isbn(), livre);
    }

    /**
     * Inscrit un membre.
     *
     * @param membre le membre a inscrire
     */
    public void inscrire(Membre membre) {
        Objects.requireNonNull(membre);
        membres.put(membre.getId(), membre);
    }

    /**
     * Emprunte un livre pour un membre.
     *
     * @param idMembre identifiant du membre
     * @param isbn     ISBN du livre
     * @param date     date de l'emprunt
     * @return l'emprunt cree
     * @throws IllegalStateException si le livre est deja emprunte ou si le membre a atteint la limite
     */
    public Emprunt emprunter(int idMembre, String isbn, LocalDate date) {
        var membre = membres.get(idMembre);
        var livre = catalogue.get(isbn);
        if (membre == null || livre == null) {
            throw new IllegalArgumentException("membre ou livre inconnu");
        }
        if (estEmprunte(isbn)) {
            throw new IllegalStateException("livre deja emprunte : " + isbn);
        }
        if (membre.getEmprunts().size() >= MAX_EMPRUNTS) {
            throw new IllegalStateException("limite d'emprunts atteinte");
        }
        if (membre.estBloque()) {
            throw new IllegalStateException("membre bloque");
        }
        var emprunt = Emprunt.standard(livre, membre, date);
        membre.ajouterEmprunt(emprunt);
        empruntsEnCours.add(emprunt);
        return emprunt;
    }

    /**
     * Rend un livre.
     *
     * @param isbn ISBN du livre rendu
     * @param date date du retour
     * @return la penalite a payer, en euros
     */
    public double rendre(String isbn, LocalDate date) {
        for (var emprunt : empruntsEnCours) {
            if (emprunt.livre().isbn() == isbn) {
                empruntsEnCours.remove(emprunt);
                emprunt.membre().retirerEmprunt(emprunt);
                var retard = emprunt.joursDeRetard(date);
                if (retard > 0) {
                    emprunt.membre().signalerRetard();
                }
                return PenaliteCalculateur.penalite(retard);
            }
        }
        throw new IllegalArgumentException("aucun emprunt pour " + isbn);
    }

    /**
     * Indique si un livre est actuellement emprunte.
     *
     * @param isbn ISBN du livre
     * @return vrai si le livre est emprunte
     */
    public boolean estEmprunte(String isbn) {
        return empruntsEnCours.stream().anyMatch(e -> e.livre().isbn().equals(isbn));
    }

    public int nombreDeLivres() {
        return catalogue.size();
    }

    public List<Livre> rechercherParAuteur(String auteur) {
        var resultat = new ArrayList<Livre>();
        for (var livre : catalogue.values()) {
            if (livre.auteur().toLowerCase().contains(auteur.toLowerCase())) {
                resultat.add(livre);
            }
        }
        return resultat;
    }

    /**
     * Donne le titre du livre le plus ancien du catalogue.
     *
     * @return le titre
     */
    public String titreLePlusAncien() {
        Livre plusAncien = null;
        for (var livre : catalogue.values()) {
            if (plusAncien == null || livre.annee() < plusAncien.annee()) {
                plusAncien = livre;
            }
        }
        return plusAncien.titre();
    }

    /**
     * Liste les emprunts en retard.
     *
     * @param date date de reference
     * @return les emprunts en retard
     */
    public List<Emprunt> empruntsEnRetard(LocalDate date) {
        var total = empruntsEnCours.size();
        List<Emprunt> retards = new ArrayList<>();
        for (var e : empruntsEnCours) {
            if (e.estEnRetard(date)) {
                retards.add(e);
            }
        }
        System.out.println("Emprunts en retard : " + retards.size());
        return retards;
    }
}
