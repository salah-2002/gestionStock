package gestionStock;
import java.util.Scanner;

public class GestionStock {
    private static Produit[] produits = new Produit[100];
    private static int produitCount = 0;

    public static void printMenu() {
        System.out.println("----- Gestion de Stock -----");
        System.out.println("1. Ajouter un produit");
        System.out.println("2. Modifier un produit");
        System.out.println("3. Supprimer un produit");
        System.out.println("4. Afficher la liste des produits");
        System.out.println("5. Rechercher un produit");
        System.out.println("6. Calculer la valeur totale du stock");
        System.out.println("0. Quitter");
        System.out.print("Choisissez une option : ");
    }

    public static void ajouterProduit(Produit produit) {
        if (produitCount >= produits.length) {
            System.out.println("Erreur : capacité maximale atteinte.");
            return;
        }
        for (int i = 0; i < produitCount; i++) {
            if (produits[i].getCode() == produit.getCode()) {
                System.out.println("Erreur : le code du produit doit être unique.");
                return;
            }
        }
        produits[produitCount++] = produit;
        System.out.println("Produit ajouté avec succès.");
    }

    public static void modifierProduit(int code, String nouveauNom, int nouvelleQuantite, double nouveauPrix) {
        for (int i = 0; i < produitCount; i++) {
            if (produits[i].getCode() == code) {
                produits[i].setNom(nouveauNom);
                produits[i].setQuantite(nouvelleQuantite);
                produits[i].setPrix(nouveauPrix);
                System.out.println("Produit modifié avec succès.");
                return;
            }
        }
        System.out.println("Erreur : produit introuvable.");
    }

    public static void supprimerProduit(int code) {
        for (int i = 0; i < produitCount; i++) {
            if (produits[i].getCode() == code) {
                for (int j = i; j < produitCount - 1; j++) {
                    produits[j] = produits[j + 1];
                }
                produits[--produitCount] = null;
                System.out.println("Produit supprimé avec succès.");
                return;
            }
        }
        System.out.println("Erreur : produit introuvable.");
    }

    public static void afficherProduits() {
        if (produitCount == 0) {
            System.out.println("Aucun produit en stock.");
            return;
        }
        for (int i = 0; i < produitCount; i++) {
            System.out.println(produits[i]);
        }
    }

    public static void rechercherProduit(String nom) {
        boolean found = false;
        for (int i = 0; i < produitCount; i++) {
            if (produits[i].getNom().equalsIgnoreCase(nom)) {
                System.out.println(produits[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Aucun produit trouvé avec ce nom.");
        }
    }

    public static void calculerValeurStock() {
        double valeurTotale = 0;
        for (int i = 0; i < produitCount; i++) {
            valeurTotale += produits[i].calculerValeur();
        }
        System.out.println("Valeur totale du stock : " + valeurTotale);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            printMenu();
            choix = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choix) {
                case 1:
                    System.out.print("Entrez le code : ");
                    int code = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Entrez le nom : ");
                    String nom = scanner.nextLine();
                    System.out.print("Entrez la quantité : ");
                    int quantite = scanner.nextInt();
                    System.out.print("Entrez le prix : ");
                    double prix = scanner.nextDouble();
                    ajouterProduit(new Produit(code, nom, quantite, prix));
                    break;
                case 2:
                    System.out.print("Entrez le code du produit à modifier : ");
                    code = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Entrez le nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Entrez la nouvelle quantité : ");
                    int nouvelleQuantite = scanner.nextInt();
                    System.out.print("Entrez le nouveau prix : ");
                    double nouveauPrix = scanner.nextDouble();
                    modifierProduit(code, nouveauNom, nouvelleQuantite, nouveauPrix);
                    break;
                case 3:
                    System.out.print("Entrez le code du produit à supprimer : ");
                    code = scanner.nextInt();
                    supprimerProduit(code);
                    break;
                case 4:
                    afficherProduits();
                    break;
                case 5:
                    System.out.print("Entrez le nom du produit à rechercher : ");
                    nom = scanner.nextLine();
                    rechercherProduit(nom);
                    break;
                case 6:
                    calculerValeurStock();
                    break;
                case 0:
                    System.out.println("Au revoir!");
                    break;
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
            }
        } while (choix != 0);

        scanner.close();
    }
}
