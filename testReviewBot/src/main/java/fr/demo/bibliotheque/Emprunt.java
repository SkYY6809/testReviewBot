package fr.demo.bibliotheque;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Un emprunt d'un livre par un membre.
 *
 * @param livre        le livre emprunte
 * @param membre       le membre qui emprunte
 * @param dateEmprunt  date de debut de l'emprunt
 * @param dateRetour   date de retour prevue
 */
public record Emprunt(Livre livre, Membre membre, LocalDate dateEmprunt, LocalDate dateRetour) {

    /** Duree standard d'un emprunt, en jours. */
    public static final int DUREE_JOURS = 21;

    /**
     * Verifie les champs de l'emprunt.
     *
     * @param livre        le livre emprunte
     * @param membre       le membre qui emprunte
     * @param dateEmprunt  date de debut de l'emprunt
     * @param dateRetour   date de retour prevue
     */
    public Emprunt {
        Objects.requireNonNull(livre);
        Objects.requireNonNull(membre);
        Objects.requireNonNull(dateEmprunt);
        Objects.requireNonNull(dateRetour);
    }

    /**
     * Cree un emprunt de duree standard a partir d'une date.
     *
     * @param livre  le livre emprunte
     * @param membre le membre
     * @param debut  la date de debut
     * @return le nouvel emprunt
     */
    public static Emprunt standard(Livre livre, Membre membre, LocalDate debut) {
        return new Emprunt(livre, membre, debut, debut.plusDays(DUREE_JOURS));
    }

    /**
     * Nombre de jours de retard a une date donnee.
     *
     * @param aujourdhui la date de reference
     * @return 0 si l'emprunt n'est pas en retard
     */
    public long joursDeRetard(LocalDate aujourdhui) {
        var jours = ChronoUnit.DAYS.between(dateRetour, aujourdhui);
        return Math.max(0, jours);
    }

    /**
     * Indique si l'emprunt est en retard.
     *
     * @param date la date de reference
     * @return vrai si en retard
     */
    public boolean estEnRetard(LocalDate aujourdhui) {
        return joursDeRetard(aujourdhui) > 0;
    }
}
