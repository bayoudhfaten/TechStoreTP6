package techstore;

public class Administrateur extends Personne {
    private Stock stock;
    public Administrateur(int id, String nom, String prenom, Adresse adresse) {
        super(id, nom, prenom, adresse);
        this.stock = new Stock();
    }

    public Administrateur(int id, String nom, String prenom, Adresse adresse, Stock stock) {
        super(id, nom, prenom, adresse);
        this.stock = stock;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void ajouterArticle(int ID, String nom, String reference, double prix, Long qte) {
        stock.ajouterArticle(ID, nom, reference, prix, qte);
    }

    public void ajouterArticle(Element e) {
        stock.getArticleList().add(e);
    }

    public void modifierArticle(int ID, String nom, String reference, double prix, Long qte) {
        stock.modifierArticle(ID, nom, reference, prix, qte);
    }

    public void supprimerArticle(String reference) {
        stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur : " + super.toString() + "\nStock :\n" + stock.toString();
    }
}
