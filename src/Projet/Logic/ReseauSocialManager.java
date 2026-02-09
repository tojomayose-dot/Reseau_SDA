package Projet.Logic;

import Projet.Entites.Publication;
import Projet.Entites.Utilisateur; // Importation de l'entité
import Projet.Structures.Graphe;      // Importation de la structure
import Projet.Entites.Commentaire;

public class ReseauSocialManager {
    private Graphe grapheSocial;

    public ReseauSocialManager() {
        this.grapheSocial = new Graphe();
    }

    public void inscrireUtilisateur(int id, String nom, String date) {
        if (grapheSocial.chercherParNom(nom) != null) {
            System.out.println("Erreur : Cet utilisateur existe déjà !");
            return;
        }
        Utilisateur nouvelUser = new Utilisateur(id, nom, date);
        grapheSocial.ajouterUtilisateur(nouvelUser);
    }

    public void creerAmitie(String nom1, String nom2) {
        Utilisateur u1 = grapheSocial.chercherParNom(nom1);
        Utilisateur u2 = grapheSocial.chercherParNom(nom2);

        if (u1 != null && u2 != null) {
            u1.amis.ajouterAmi(u2);
            u2.amis.ajouterAmi(u1);

            u1.soldePortefeuille += 5000;
            u2.soldePortefeuille += 5000;

            // maj 
            u1.mettreAJourRang();
            u2.mettreAJourRang();

            System.out.println("Nouveau lien :" + u1.nom + " et" + u2.nom + "gagent chacun 5000 ar !");
        } else {
            System.out.println("Erreur : Un des utilisateurs n'existe pas.");
        }
    }
    public void afficherStatistiques() {
        System.out.println("--- STATISTIQUES DU RÉSEAU ---");
        System.out.println("Nombre total d'utilisateurs : " + grapheSocial.obtenirTotalUtilisateurs());

        Utilisateur pop = grapheSocial.trouverPlusPopulaire();
        if (pop != null) {
            System.out.println("Utilisateur le plus populaire : " + pop.nom);
        }
    }
    public void afficherUtilisateurLePlusActif() {
        Utilisateur actif = grapheSocial.trouverPlusActif();
        if (actif != null) {
            int total = actif.publications.compterPublications();
            System.out.println("L'utilisateur le plus actif est : " + actif.nom + " avec " + total + " publications.");
        } else {
            System.out.println("Aucun utilisateur dans le réseau.");
        }
    }
    public void chercherLien(String nom1, String nom2) {
        Utilisateur u1 = grapheSocial.chercherParNom(nom1);
        Utilisateur u2 = grapheSocial.chercherParNom(nom2);
        if (u1 != null && u2 != null) {
            grapheSocial.trouverChemin(u1, u2);
        } else {
            System.out.println("Un des utilisateurs n'existe pas.");
        }
    }
    public void supprimerCompte(String nom) {
        Utilisateur u = grapheSocial.chercherParNom(nom);
        if (u == null) {
            System.out.println("Erreur : Suppression impossible, l'utilisateur '" + nom + "' n'existe pas.");
            return;
        }
        grapheSocial.supprimerUtilisateurGlobal(u);
    }
    public void afficherTopPublication() {
        Publication top = grapheSocial.trouverPublicationLaPlusCommentee();
        if (top != null) {
            System.out.println("La publication la plus commentée est : '" + top.contenu + "'");
            System.out.println("Nombre de commentaires : " + top.commentaires.compterCommentaires());
        } else {
            System.out.println("Aucune publication trouvée.");
        }
    }
    public void afficherAmisDe(String nom) {
        Utilisateur u = grapheSocial.chercherParNom(nom);
        if (u != null) {

            int nbAmis = u.amis.compterAmis();

            // on affiche le rang 
            System.out.println("\n--- PROFIL DE " + u.nom.toUpperCase() + " ---");
            System.out.println("Statut actuel : [" + u.rang + "]");
            System.out.println("Abonnes : " + nbAmis);
            System.out.println(" Depenses : " + u.depensesTotales + "Ar");
            System.out.println("Liste des amis :");
            u.amis.afficherAmis();
        } else {
            System.out.println("Erreur : L'utilisateur '" + nom + "' n'existe pas dans le système.");
        }
    }


    public void ajouterPublication(String nomAuteur, String contenu) {
        Utilisateur auteur = grapheSocial.chercherParNom(nomAuteur);

        if (auteur != null) {

            //verif nombre actuel de publication
            int nbActuel = auteur.publications.compterPublications();
            int limite = auteur.obtenirLimitePublication();

            // comparer avec la limite du rang
            if (nbActuel >= limite) {
                System.out.println("--- BLOCAGE ---");
                System.out.println("Limite :" + limite + "posts. Ajouter plus d'amis pour passer au rang superieu !");
                return;
            }

            // TARIF
            int tarif = auteur.obtenirTarifPublication();
            auteur.depensesTotales += tarif;

            // si C bon on cree la pub
            int idPub = nbActuel + 1;
            Publication nouvelle = new Publication(idPub, contenu, "29/12/2025");
            auteur.publications.ajouter(nouvelle);

            System.out.println("Succes ! Cout de l'operation " + tarif + " Ar"); 
            System.out.println(("Total depense par " + auteur.nom + " : " + auteur.depensesTotales + " Ar"));
        } else {
            System.out.println("Erreur : L'utilisateur '" + nomAuteur + "' n'existe pas.");
        }
    }

    
    public void afficherFilActualite(String nomUser) {
        // 1. On cherche l'utilisateur dans le graphe
        Utilisateur u = grapheSocial.chercherParNom(nomUser);

        if (u != null) {
            System.out.println("\n=============================================");
            System.out.println("   FIL D'ACTUALITÉ DE : " + u.nom.toUpperCase());
            System.out.println("=============================================");

            // 2. Afficher d'abord ses propres publications
            System.out.println("\n[ MES PUBLICATIONS ]");
            u.publications.afficherToutes();

            // 3. Afficher les publications de ses amis
            System.out.println("\n[ PUBLICATIONS DE MES AMIS ]");
            u.amis.afficherPublicationsDesAmis();

            System.out.println("\n=============================================");
        } else {
            System.out.println("Erreur : L'utilisateur '" + nomUser + "' n'existe pas.");
        }
    }
    public void ajouterCommentaire(String nomMoi, String nomAuteurPost, String motCle, String texte) {
        Utilisateur auteurPost = grapheSocial.chercherParNom(nomAuteurPost);
        if (auteurPost != null) {
            Publication p = auteurPost.publications.getTete();
            boolean trouve = false;
            while (p != null) {
                // Recherche insensible à la casse
                if (p.contenu.toLowerCase().contains(motCle.toLowerCase())) {
                    // Utilisation du constructeur corrigé
                    Commentaire nouveau = new Commentaire(nomMoi, texte);
                    p.commentaires.enfiler(nouveau);
                    System.out.println("Succès : Commentaire de " + nomMoi + " ajouté.");
                    trouve = true;
                    break;
                }
                p = p.suivante;
            }
            if (!trouve) System.out.println("Erreur : Aucune publication trouvée.");
        } else {
            System.out.println("Erreur : Auteur du post introuvable.");
        }
    }
}