package eva.dev.model;

public class Livre {

    // Attributs
    private int id;
    private String titre;
    private String auteur;
    private volatile boolean disponible;

    // Constructeur
    public Livre(int id, String titre, String auteur,
                 boolean disponible) {

        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = disponible;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}