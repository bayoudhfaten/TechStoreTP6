package techstore;

public class Article {
    private int ID;
    private String nom;
    private String reference;
    private double prix;

    public Article(int ID, String nom, String reference, double prix) {
        this.ID = ID;
        this.nom = nom;
        this.reference = reference;
        this.prix = prix;
    }

    public int getID() { 
    	return ID; 
    }
    public void setID(int ID) { 
    	this.ID = ID; 
    }

    public String getNom() { 
    	return nom; 
    }
    public void setNom(String nom) { 
    	this.nom = nom; 
    }
    public String getReference() {
    	return reference; 
    }
    public void setReference(String reference) { 
    	this.reference = reference; 
    }
    public double getPrix() { 
    	return prix; 
    }
    public void setPrix(double prix) { 
    	this.prix = prix; 
    }
    @Override
    public String toString() {
        return ID + " | " + nom + " | " + reference + " | " + prix + " DT";
    }
}
