package Projet.Entites;

import java.util.Date;

public class Commentaire {
    public int id;
    public String auteur;
    public String contenu;
    public String dateHeure;
    public Commentaire suivant;

    // Constructeur principal utilisé par le Manager
    public Commentaire(String auteur, String contenu) {
        this.auteur = auteur;
        this.contenu = contenu;
        this.dateHeure = new Date().toString();
        this.suivant = null;
    }

    // Constructeur secondaire avec ID
    public Commentaire(int id, String auteur, String contenu) {
        this.id = id;
        this.auteur = auteur;
        this.contenu = contenu;
        this.dateHeure = new Date().toString();
        this.suivant = null;
    }
}