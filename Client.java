package techstore;

import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;
    public Client(int id, String nom, String prenom, Adresse adresse, ArrayList<Element> panier) {
        super(id, nom, prenom, adresse);
        this.panier = panier;
    }
    public Client(int id, String nom, String prenom, Adresse adresse) {
        super(id, nom, prenom, adresse);
        this.panier = new ArrayList<Element>();
    }
    public ArrayList<Element> getPanier() {
        return panier;
    }
    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }
    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, Long qte) {
        Element s = stock.trouverArticle(reference);
        if (s == null) {
            System.out.println("Article introuvable en stock.");
            return;
        }
        Element p = trouverArticle(reference);
        long dejaDansPanier = (p == null) ? 0 : p.getQuantite();
        if (qte <= 0 || dejaDansPanier + qte > s.getQuantite()) {
            System.out.println("Quantité invalide ou insuffisante en stock.");
            return;
        }
        if (p != null) {
            p.setQuantite(dejaDansPanier + qte);
        } else {
            panier.add(new Element(s.getArticle(), qte));
        }
    }
    public void mettreAjourQuantite(String reference, Long qte) {
        Element p = trouverArticle(reference);
        if (p == null) {
            System.out.println("Article absent du panier.");
        } else if (qte <= 0) {
            panier.remove(p);
        } else {
            p.setQuantite(qte);
        }
    }
    public void supprimerArticle(String reference) {
        Element p = trouverArticle(reference);
        if (p != null) {
            panier.remove(p);
        } else {
            System.out.println("Article absent du panier.");
        }
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        String s = "Client : " + super.toString() + "\nPanier :\n";
        for (Element e : panier) {
            s += e.toString() + "\n";
        }
        return s;
    }

    public void afficherMonPanier() {
        System.out.println(this.toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    double genererFacture() {
        double total = 0;
        System.out.println("Facture N° " + idFacture);
        System.out.println("Article\tQuantite\tPrix");

        for (Element e : panier) {
            total += e.getPrixArticle() * e.getQuantite();
            System.out.println(e.getReferenceArticle() + "\t" + e.getQuantite() + "\t" + e.getPrixArticle());
        }
        System.out.println("Total : " + total);

        idFacture++;
        return total;
    }
    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Panier vide.");
            return;
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " DT");

        for (Element p : panier) {
            Element s = stock.trouverArticle(p.getReferenceArticle());
            if (s != null) {
                long reste = s.getQuantite() - p.getQuantite();
                if (reste <= 0) {
                    stock.supprimerArticle(p.getReferenceArticle());
                } else {
                    s.setQuantite(reste);
                }
            }
        }
        panier.clear();
    }
}
