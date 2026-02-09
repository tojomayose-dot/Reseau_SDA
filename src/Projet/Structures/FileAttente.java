package Projet.Structures;

import Projet.Entites.Commentaire;

public class FileAttente {
    private Commentaire front; // Désigne maintenant le commentaire le plus récent

    public void enfiler(Commentaire nouveau) {
        if (front == null) {
            front = nouveau;
        } else {
            // Logique d'insertion au début : le nouveau pousse l'ancien
            nouveau.suivant = front;
            front = nouveau;
        }
    }

    public void afficherCommentaires() {
        Commentaire courant = front;
        if (courant == null) {
            System.out.println("      (Aucun commentaire)");
            return;
        }
        while (courant != null) {
            // Affiche l'auteur au lieu de null
            System.out.println("      - " + courant.auteur + " : " + courant.contenu + " [" + courant.dateHeure + "]");
            courant = courant.suivant;
        }
    }

    public int compterCommentaires() {
        int compteur = 0;
        Commentaire courant = front;
        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }
        return compteur;
    }
}