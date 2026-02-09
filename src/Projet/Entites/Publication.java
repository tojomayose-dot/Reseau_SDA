package Projet.Entites;

import Projet.Structures.FileAttente; // Pour les commentaires (File)

public class Publication {
    public int id;
    public String contenu;
    public String dateHeure;
    public FileAttente commentaires; // Les commentaires sont dans une file
    public Publication suivante;    // Pointeur pour la liste chaînée

    public Publication(int id, String contenu, String dateHeure) {
        this.id = id;
        this.contenu = contenu;
        this.dateHeure = dateHeure;
        this.commentaires = new FileAttente(); // À créer si pas encore fait
        this.suivante = null;
    }
}