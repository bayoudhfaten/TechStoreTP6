package techstore;

public class Element {
    private Article article;
    private Long quantite;
    public Element(int ID, String nom, String reference, double prix, Long qte) {
        this.article = new Article(ID, nom, reference, prix);
        this.quantite = qte;
    }
    public Element(Article article, Long qte) {
        this.article = article;
        this.quantite = qte;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public Long getQuantite() {
        return quantite;
    }

    public void setQuantite(Long quantite) {
        this.quantite = quantite;
    }

    public String getReferenceArticle() {
        return article.getReference();
    }

    public double getPrixArticle() {
        return article.getPrix();
    }

    @Override
    public String toString() {
        return article + " | Qté : " + quantite;
    }
}
