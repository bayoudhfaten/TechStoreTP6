package techstore;
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static int lireInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print(msg);
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }
    static long lireLong(String msg) {
        System.out.print(msg);
        while (!sc.hasNextLong()) {
            sc.next();
            System.out.print(msg);
        }
        long v = sc.nextLong();
        sc.nextLine();
        return v;
    }
    static double lireDouble(String msg) {
        System.out.print(msg);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print(msg);
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }
    static String lireString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }
    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur(1, "Ben Ali", "Salah",
                new Adresse("Rue de la Liberté", "Monastir", 5000), stock);
        Client client = new Client(2, "Trabelsi", "Amel",
                new Adresse("Avenue Habib Bourguiba", "Sousse", 4000));
        gerant.ajouterArticle(1, "Souris", "A1", 25.5, 10L);
        gerant.ajouterArticle(2, "Clavier", "A2", 60, 5L);
        gerant.ajouterArticle(3, "Ecran", "A3", 450, 3L);
        int choix;
        do {
            choix = lireInt("\n0 : Gérant, 1 : Client, 2 : Quitter\n> ");
            if (choix == 0) {
                menuGerant(gerant);
            } else if (choix == 1) {
                menuClient(client, stock);
            }
        } while (choix != 2);

        System.out.println("Au revoir !");
    }
    static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            choix = lireInt("\n--- Menu Gérant ---\n"
                    + "0 : Ajouter un article\n"
                    + "1 : Modifier un article\n"
                    + "2 : Supprimer un article\n"
                    + "3 : Afficher le stock\n"
                    + "4 : Afficher mes informations\n"
                    + "5 : Quitter\n> ");
            switch (choix) {
                case 0:
                    gerant.ajouterArticle(lireInt("ID : "), lireString("Nom : "),
                            lireString("Référence : "), lireDouble("Prix : "),
                            lireLong("Quantité : "));
                    break;
                case 1:
                    if (gerant.getStock().trouverArticle(lireString("Référence à modifier : ")) == null) {
                        System.out.println("Référence introuvable.");
                    }
                    break;
                case 2:
                    gerant.supprimerArticle(lireString("Référence à supprimer : "));
                    break;
                case 3:
                    gerant.afficherStock();
                    break;
                case 4:
                    System.out.println(gerant);
                    break;
            }
        } while (choix != 5);
    }
    static void menuClient(Client client, Stock stock) {
        System.out.println("Bonjour cher/chère client(e)");
        int choix;
        do {
            choix = lireInt("\n--- Menu Client ---\n"
                    + "0 : Ajouter un article au panier\n"
                    + "1 : Consulter mon panier\n"
                    + "2 : Consulter les articles en stock\n"
                    + "3 : Mettre à jour la quantité d'un article dans le panier\n"
                    + "4 : Supprimer un article du panier\n"
                    + "5 : Finaliser la commande\n"
                    + "6 : Annuler la commande\n"
                    + "7 : Quitter\n> ");
            switch (choix) {
                case 0:
                    client.ajouterAuPanier(stock, lireString("Référence : "), lireLong("Quantité : "));
                    break;
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2:
                    if (lireInt("0 : Croissant, 1 : Décroissant\n> ") == 0) {
                        client.afficherStockCroissant(stock);
                    } else {
                        client.afficherStockDecroissant(stock);
                    }
                    break;
                case 3:
                    client.mettreAjourQuantite(lireString("Référence : "), lireLong("Nouvelle quantité : "));
                    break;
                case 4:
                    client.supprimerArticle(lireString("Référence : "));
                    break;
                case 5:
                    client.finaliserCommande(stock);
                    break;
                case 6:
                    client.annulerCommande();
                    break;
            }
        } while (choix != 7);
    }
}
