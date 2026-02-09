package Projet.Structures;

import Projet.Entites.Publication;

public class ListePublications {
    private Publication tete; // La publication la plus récente

    public void ajouter(Publication nouvelle) {
        if (tete == null) {
            tete = nouvelle;
        } else {
            // Ajout au début : la plus récente est toujours la tête
            nouvelle.suivante = tete;
            tete = nouvelle;
        }
    }

    public void afficherToutes() {
        Publication courante = tete;
        if (courante == null) {
            System.out.println("   (Aucune publication)");
            return;
        }
        while (courante != null) {
            System.out.println("   Post [" + courante.dateHeure + "] : " + courante.contenu);
            // On affiche les commentaires (le plus récent sera en haut)
            courante.commentaires.afficherCommentaires();
            courante = courante.suivante;
        }
    }

    public Publication getTete() { return tete; }

    public int compterPublications() {
        int c = 0;
        Publication p = tete;
        while(p != null) { c++; p = p.suivante; }
        return c;
    }
}