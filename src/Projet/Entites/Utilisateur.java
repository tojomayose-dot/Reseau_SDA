package Projet.Entites;

// On importe les structures car l'utilisateur va les utiliser
import Projet.Structures.ListePublications;
import Projet.Structures.ListeAmis;

public class Utilisateur {
    public int id;
    public String nom;
    public String dateInscription;
    public String rang; // lite, premium et gold
    public double depensesTotales = 0;
    public double soldePortefeuille = 0;

    // Initialisation des structures personnalisees
    public ListePublications publications;
    public ListeAmis amis;

    public Utilisateur(int id, String nom, String dateInscription) {
        this.id = id;
        this.nom = nom;
        this.dateInscription = dateInscription;
        this.publications = new ListePublications();
        this.amis = new ListeAmis();
        this.rang = "Lite"; //Par defaut
    }

    public void mettreAJourRang() {
        int nbamis =this.amis.compterAmis();
        if (nbamis <= 2) {
            this.rang = "Lite";
        } else if (nbamis <= 10) {
            this.rang = "Premium";
        } else {
            this.rang = "Gold";
        }
    }

    public int obtenirLimitePublication() {
        switch ( (this.rang)) {
            case "Lite":
                return 10;
            case "Premium":
                return 20;
            case "Gold":
                return Integer.MAX_VALUE; // illim
            default:
                return 10;
        }
    }

    public int obtenirTarifPublication() {
        switch (this.rang) {
            case "Lite":
                return 0;
            case "Premium":
                return 1000;
            case "Gold":
                return 2000;
            default:
                return 0;
        }
    }
}