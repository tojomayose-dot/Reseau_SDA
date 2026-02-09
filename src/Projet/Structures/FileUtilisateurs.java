package Projet.Structures;
import Projet.Entites.Utilisateur;

public class FileUtilisateurs {
    private Noeud node;
    private class Noeud {
        Utilisateur u;
        Noeud suivant;
        Noeud(Utilisateur u) { this.u = u; }
    }
    private Noeud front, rear;

    public void enfiler(Utilisateur u) {
        Noeud n = new Noeud(u);
        if (rear == null) { front = rear = n; }
        else { rear.suivant = n; rear = n; }
    }

    public Utilisateur defiler() {
        if (front == null) return null;
        Utilisateur u = front.u;
        front = front.suivant;
        if (front == null) rear = null;
        return u;
    }

    public boolean estVide() { return front == null; }
}