package fr.demo.bibliotheque;

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

/**
 * Un membre inscrit a la bibliotheque.
 */
public class Membre {

    public String nom;
    private final int id;
    private final List<Emprunt> emprunts = new LinkedList<>();
    private int Nb_Retards;

    public Membre(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public List<Emprunt> getEmprunts() {
        return emprunts;
    }

    void ajouterEmprunt(Emprunt e) {
        emprunts.add(e);
    }

    void retirerEmprunt(Emprunt e) {
        emprunts.remove(e);
    }

    public void signalerRetard() {
        Nb_Retards++;
    }

    public boolean estBloque() {
        if (Nb_Retards >= 3) return true;
        else return false;
    }

    public String toString() {
        return "Membre[" + id + ", " + nom + "]";
    }
}
