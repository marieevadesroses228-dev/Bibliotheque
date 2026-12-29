package eva.dev.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Emprunt {

    // Attributs
    private final String emailLecteur;
    private final int idLivre;
    private final String titre;
    private final String auteur;
    private final LocalDateTime dateEmprunt;

    // Constructeur
    public Emprunt(String emailLecteur, int idLivre,
                   String titre, String auteur,
                   LocalDateTime dateEmprunt) {

        this.emailLecteur = emailLecteur;
        this.idLivre = idLivre;
        this.titre = titre;
        this.auteur = auteur;
        this.dateEmprunt = dateEmprunt;
    }

    // Getters
    public String getEmailLecteur() {
        return emailLecteur;
    }

    public int getIdLivre() {
        return idLivre;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public LocalDateTime getDateEmprunt() {
        return dateEmprunt;
    }

    // Formatage de la date
    public String getDateFormatee() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return dateEmprunt.format(formatter);
    }

    public String getStatut() {
        return "Emprunté";
    }
}