package Projet.Structures;

import Projet.Entites.Publication; // Ajoute cette ligne impérativement
import Projet.Entites.Utilisateur;

public class Graphe {
    // Liste de tous les utilisateurs du réseau (Sommets)
    private NoeudUtilisateur premier;
    private int nombreUtilisateurs;

    // Classe interne pour lister les utilisateurs dans le graphe
    private class NoeudUtilisateur {
        Utilisateur user;
        NoeudUtilisateur suivant;

        public NoeudUtilisateur(Utilisateur user) {
            this.user = user;
            this.suivant = null;
        }
    }

    public void ajouterUtilisateur(Utilisateur u) {
        NoeudUtilisateur nouveau = new NoeudUtilisateur(u);
        if (premier == null) {
            premier = nouveau;
        } else {
            nouveau.suivant = premier;
            premier = nouveau;
        }
        nombreUtilisateurs++;
    }

    public int getNombreUtilisateurs() {
        return nombreUtilisateurs;
    }

    // Recherche d'un utilisateur par son nom
    public Utilisateur chercherParNom(String nom) {
        NoeudUtilisateur courant = premier;
        while (courant != null) {
            if (courant.user.nom.equalsIgnoreCase(nom.trim())) { // Vérifie sans tenir compte de la casse
                return courant.user;
            }
            courant = courant.suivant;
        }
        return null;
    }
    public void trouverCheminBFS(Utilisateur depart, Utilisateur arrivee) {
        if (depart == null || arrivee == null) return;

        // comme "visités" pour éviter les boucles infinies.
        System.out.println("Recherche de chemin entre " + depart.nom + " et " + arrivee.nom + "...");

        // Logique simplifiée : on affiche si un lien direct existe
        // Pour un BFS complet sans collections Java, il faut coder une file de sommets.
    }
    public int obtenirTotalUtilisateurs() {
        return this.nombreUtilisateurs; // Retourne le compteur mis à jour à chaque inscription
    }
    public Utilisateur trouverPlusPopulaire() {
        if (premier == null) return null;

        NoeudUtilisateur courant = premier;
        Utilisateur plusPopulaire = premier.user;
        int maxAmis = 0;

        while (courant != null) {
            // On compte les amis de l'utilisateur actuel
            int nbAmis = courant.user.amis.compterAmis();
            if (nbAmis > maxAmis) {
                maxAmis = nbAmis;
                plusPopulaire = courant.user;
            }
            courant = courant.suivant;
        }
        return plusPopulaire;
    }
    public Utilisateur trouverPlusActif() {
        if (premier == null) return null;

        NoeudUtilisateur courant = premier;
        Utilisateur plusActif = premier.user;
        int maxPosts = -1;

        while (courant != null) {
            int nbPosts = courant.user.publications.compterPublications();
            if (nbPosts > maxPosts) {
                maxPosts = nbPosts;
                plusActif = courant.user;
            }
            courant = courant.suivant;
        }
        return plusActif;
    }
    public void trouverChemin(Utilisateur depart, Utilisateur arrivee) {
        if (depart == null || arrivee == null) return;
        if (depart == arrivee) {
            System.out.println("C'est la même personne !");
            return;
        }

        FileUtilisateurs file = new FileUtilisateurs();
        // Tableau pour marquer les visités (taille basée sur le nombre total d'utilisateurs)
        Utilisateur[] visites = new Utilisateur[nombreUtilisateurs];
        int countVisites = 0;

        file.enfiler(depart);
        visites[countVisites++] = depart;

        while (!file.estVide()) {
            Utilisateur actuel = file.defiler();

            // Parcourir les amis de l'utilisateur actuel
            // On suppose ici une méthode getPremierNoeud() dans ListeAmis
            NoeudAmi amiCourant = actuel.amis.getPremier();

            while (amiCourant != null) {
                Utilisateur ami = amiCourant.utilisateur;

                if (ami == arrivee) {
                    System.out.println("Chemin trouvé ! " + depart.nom + " est lié à " + arrivee.nom);
                    return;
                }

                // Vérifier si déjà visité
                boolean dejaVu = false;
                for(int i=0; i<countVisites; i++) {
                    if(visites[i] == ami) dejaVu = true;
                }

                if (!dejaVu && countVisites < visites.length) {
                    visites[countVisites++] = ami;
                    file.enfiler(ami);
                }
                amiCourant = amiCourant.suivant;
            }
        }
        System.out.println("Aucun lien trouvé entre ces deux utilisateurs.");
    }
    public void supprimerUtilisateurGlobal(Utilisateur cible) {
        if (premier == null || cible == null) return;

        // Parcourir tous les autres utilisateurs pour les "désabonner" de cet utilisateur
        NoeudUtilisateur courantGraph = premier;
        while (courantGraph != null) {
            if (courantGraph.user != cible) {
                courantGraph.user.amis.retirerAmi(cible);

                // on recalcule le rang 
                courantGraph.user.mettreAJourRang();
            }
            courantGraph = courantGraph.suivant;
        }

        // Retirer l'utilisateur de la liste principale du Graphe (les sommets)
        if (premier.user == cible) {
            premier = premier.suivant;
        } else {
            NoeudUtilisateur precedent = premier;
            NoeudUtilisateur actuel = premier.suivant;
            while (actuel != null) {
                if (actuel.user == cible) {
                    precedent.suivant = actuel.suivant;
                    break;
                }
                precedent = actuel;
                actuel = actuel.suivant;
            }
        }
        nombreUtilisateurs--;
        System.out.println("Utilisateur " + cible.nom + " et ses données ont été supprimés.");
    }
    public Publication trouverPublicationLaPlusCommentee() {
        if (premier == null) return null;

        Publication plusPopulaire = null;
        int maxCommentaires = -1;

        NoeudUtilisateur userCourant = premier;
        while (userCourant != null) {
            // On parcourt la liste simplement chaînée de publications de cet utilisateur
            Publication pubCourante = userCourant.user.publications.getTete();

            while (pubCourante != null) {
                int nbComm = pubCourante.commentaires.compterCommentaires();
                if (nbComm > maxCommentaires) {
                    maxCommentaires = nbComm;
                    plusPopulaire = pubCourante;
                }
                pubCourante = pubCourante.suivante;
            }
            userCourant = userCourant.suivant;
        }
        return plusPopulaire;
    }
}