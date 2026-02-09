package Projet.Structures;

// Importation de la classe Utilisateur
import Projet.Entites.Utilisateur;

class NoeudAmi {
    public Utilisateur utilisateur;
    public NoeudAmi suivant;
    public NoeudAmi precedent;

    public NoeudAmi(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        this.suivant = null;
        this.precedent = null;
    }
}

/**
 * Structure de données : Liste Doublement Chaînée pour gérer les amis.
 */
public class ListeAmis {
    private NoeudAmi premier;
    private NoeudAmi dernier;

    public ListeAmis() {
        this.premier = null;
        this.dernier = null;
    }

    // Ajouter un ami à la liste
    public void ajouterAmi(Utilisateur nouvelAmi) {
        if (nouvelAmi == null) return;

        NoeudAmi nouveau = new NoeudAmi(nouvelAmi);
        if (premier == null) {
            premier = nouveau;
            dernier = nouveau;
        } else {
            dernier.suivant = nouveau;
            nouveau.precedent = dernier;
            dernier = nouveau;
        }
        // Message de contrôle pour confirmer l'ajout en mémoire
        System.out.println("DEBUG : L'utilisateur " + nouvelAmi.nom + " a été ajouté à la liste d'amis.");
    }

    // Afficher la liste des amis
    public void afficherAmis() {
        NoeudAmi courant = premier;

        if (courant == null) {
            System.out.println("   (Aucun ami dans la liste)");
            return;
        }

        while (courant != null) {
            if (courant.utilisateur != null) {
                System.out.println("   - " + courant.utilisateur.nom);
            }
            courant = courant.suivant;
        }
    }

    // Afficher les publications de tous les amis (Fil d'actualité)
    public void afficherPublicationsDesAmis() {
        NoeudAmi courant = premier;
        if (courant == null) {
            System.out.println("   Vous n'avez pas encore d'amis pour voir leurs publications.");
            return;
        }

        while (courant != null) {
            System.out.println("\n--- Publications de : " + courant.utilisateur.nom + " ---");
            courant.utilisateur.publications.afficherToutes();
            courant = courant.suivant;
        }
    }

    // Supprimer un ami de la liste (utilisé lors de la suppression d'un compte)
    public void retirerAmi(Utilisateur amiASupprimer) {
        NoeudAmi courant = premier;

        while (courant != null) {
            if (courant.utilisateur == amiASupprimer) {
                if (courant == premier) {
                    premier = courant.suivant;
                    if (premier != null) premier.precedent = null;
                } else if (courant == dernier) {
                    dernier = courant.precedent;
                    if (dernier != null) dernier.suivant = null;
                } else {
                    courant.precedent.suivant = courant.suivant;
                    courant.suivant.precedent = courant.precedent;
                }
                return;
            }
            courant = courant.suivant;
        }
    }

    // Compter le nombre d'amis
    public int compterAmis() {
        int compteur = 0;
        NoeudAmi courant = premier;
        while (courant != null) {
            compteur++;
            courant = courant.suivant;
        }
        return compteur;
    }

    // Getter pour accéder au premier élément (utilisé pour les algorithmes du Graphe)
    public NoeudAmi getPremier() {
        return this.premier;
    }
}