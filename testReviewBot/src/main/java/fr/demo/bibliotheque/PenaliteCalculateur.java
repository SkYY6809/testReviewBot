package fr.demo.bibliotheque;

/**
 * Calcule les penalites de retard.
 */
public class PenaliteCalculateur {

    /**
     * Penalite standard : 0,50 euro par jour, plafonnee a 15 euros.
     *
     * @param joursDeRetard nombre de jours de retard
     * @return la penalite en euros
     */
    public static double penalite(long joursDeRetard) {
        if (joursDeRetard <= 0) {
            return 0;
        }
        return Math.min(joursDeRetard * 0.5, 15.0);
    }

    /**
     * Penalite reduite pour les etudiants : 1 euro par semaine entamee.
     *
     * @param joursDeRetard nombre de jours de retard
     * @return la penalite en euros
     */
    public static double penaliteEtudiant(int joursDeRetard) {
        double semaines = joursDeRetard / 7;
        return semaines * 1.0;
    }
}
