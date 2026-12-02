package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> liste) {
        articleList = liste;
    }

    public Stock(ArrayList<Integer> ID, ArrayList<String> nom, ArrayList<String> reference,
                 ArrayList<Double> prix, ArrayList<Long> qte) {
        articleList = new ArrayList<Element>();
        for (int i = 0; i < nom.size(); i++) {
            Element e = new Element(ID.get(i), nom.get(i), reference.get(i), prix.get(i), qte.get(i));
            articleList.add(e);
        }
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<Element> liste) {
        articleList = liste;
    }

    public void ajouterArticle(int ID, String nom, String reference, double prix, Long qte) {
        Element e = new Element(ID, nom, reference, prix, qte);
        articleList.add(e);
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void modifierArticle(int ID, String nom, String reference, double prix, Long qte) {
        Element e = trouverArticle(reference);
        if (e != null) {
            e.setArticle(new Article(ID, nom, reference, prix));
            e.setQuantite(qte);
        }
    }

    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e != null) {
            articleList.remove(e);
        }
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    @Override
    public String toString() {
        return toString(articleList.toArray(new Element[0]));
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }
}