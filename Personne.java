package techstore;

public abstract class Personne {
    private int id;
    private String nom;
    private String prenom;
    private Adresse adress;

    public Personne(int id, String nom, String prenom, Adresse adress) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adress = adress;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Adresse getAdresse() {
        return adress;
    }

    public void setAdresse(Adresse adress) {
        this.adress = adress;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + prenom + " " + nom + " - Adresse : " + adress;
    }
}
