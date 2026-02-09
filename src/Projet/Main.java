package Projet;

import Projet.Logic.ReseauSocialManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ReseauSocialManager manager = new ReseauSocialManager();
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        System.out.println("=== BIENVENUE SUR VOTRE RÉSEAU SOCIAL ===");

        while (continuer) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Inscrire un utilisateur");
            System.out.println("2. Créer une amitié");
            System.out.println("3. Ajouter une publication");
            System.out.println("4. Afficher la liste d'amis");
            System.out.println("5. Afficher le fil d'actualité");
            System.out.println("6. Statistiques (Plus populaire, actif, etc.)");
            System.out.println("7. Trouver un lien (BFS)");
            System.out.println("8. Supprimer un compte");
            System.out.println("9. Quitter");
            System.out.println("10. Commenter une publication");
            System.out.print("Choix : ");

            int choix = scanner.nextInt();
            scanner.nextLine(); // Consomme le retour à la ligne restant

            switch (choix) {
                case 1:
                    System.out.print("ID : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine().trim();
                    System.out.print("Date d'inscription (JJ/MM/AAAA) : ");
                    String date = scanner.nextLine();
                    manager.inscrireUtilisateur(id, nom, date);
                    break;

                case 2:
                    System.out.print("Nom du premier ami : ");
                    String ami1 = scanner.nextLine().trim();
                    System.out.print("Nom du deuxième ami : ");
                    String ami2 = scanner.nextLine().trim();
                    manager.creerAmitie(ami1, ami2);
                    break;

                case 3:
                    System.out.print("Nom de l'auteur : ");
                    String auteur = scanner.nextLine().trim();
                    System.out.print("Contenu de la publication : ");
                    String contenu = scanner.nextLine();
                    manager.ajouterPublication(auteur, contenu); // Appel de la méthode du manager
                    break;

                case 4:
                    System.out.print("Afficher les amis de qui ? : ");
                    String nomCherche = scanner.nextLine().trim();
                    manager.afficherAmisDe(nomCherche);
                    break;

                case 5:
                    System.out.print("Voir le fil d'actualité de : ");
                    String nomFil = scanner.nextLine().trim();
                    // Appel de la méthode que nous allons créer ci-dessous
                    manager.afficherFilActualite(nomFil);
                    break;

                case 6:
                    System.out.println("\n--- STATISTIQUES ---");
                    manager.afficherTopPublication();
                    // pour ajouter  : manager.afficherUtilisateurLePlusActif();
                    break;

                case 7:
                    System.out.print("Départ (Nom) : ");
                    String dep = scanner.nextLine().trim();
                    System.out.print("Arrivée (Nom) : ");
                    String arr = scanner.nextLine().trim();
                    manager.chercherLien(dep, arr);
                    break;

                case 8:
                    System.out.print("Nom du compte à supprimer : ");
                    String aSuppr = scanner.nextLine().trim();
                    manager.supprimerCompte(aSuppr);
                    break;

                case 9:
                    continuer = false;
                    System.out.println("Fermeture de l'application...");
                    break;

                    case 10: // Replacé avant le default
                        System.out.print("Votre nom : ");
                        String moi = scanner.nextLine().trim();
                        System.out.print("Nom de l'auteur du post : ");
                        String cible = scanner.nextLine().trim();
                        System.out.print("Mot-clé du post : ");
                        String mot = scanner.nextLine().trim();
                        System.out.print("Message : ");
                        String msg = scanner.nextLine();

                        manager.ajouterCommentaire(moi, cible, mot, msg);
                        break;

                    default:
                        System.out.println("Choix invalide.");
                        break;
                }
        }
        scanner.close();
    }
}