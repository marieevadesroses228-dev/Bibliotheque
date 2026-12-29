package eva.dev.dao;

import eva.dev.model.Livre;

import java.util.ArrayList;
import java.util.List;
import eva.dev.model.Emprunt;
import java.time.LocalDateTime;

public class LivreDAO {

    // Liste des livres partagée par l'application
    private static final List<Livre> livres = new ArrayList<>();

    // Initialisation du catalogue
    static {

        livres.add(new Livre(
                1, "Le Petit Prince", "Antoine de Saint-Exupéry", true));

        livres.add(new Livre(
                2, "Les Misérables", "Victor Hugo", true));

        livres.add(new Livre(
                3, "L'Étranger", "Albert Camus", false));

        livres.add(new Livre(
                4, "Gouverneurs de la rosée", "Jacques Roumain", true));

        livres.add(new Livre(
                5, "Compère Général Soleil", "Jacques Stephen Alexis", true));

        livres.add(new Livre(
                6, "Une si longue lettre", "Mariama Bâ", false));
    }

    // Récupérer tous les livres
    public List<Livre> trouverTous() {
        return new ArrayList<>(livres);
    }

    // Rechercher un livre par son identifiant
    public Livre trouverParId(int id) {

        for (Livre livre : livres) {

            if (livre.getId() == id) {
                return livre;
            }
        }

        return null;
    }

    // Valider et enregistrer les emprunts
    public boolean emprunter(List<Integer> ids, String emailLecteur) {

        synchronized (livres) {

            if (ids.isEmpty()) {
                return false;
            }

            // Vérification de la disponibilité
            for (int id : ids) {

                Livre livre = trouverParId(id);

                if (livre == null || !livre.isDisponible()) {
                    return false;
                }
            }

            // Préparation des emprunts
            List<Emprunt> nouveauxEmprunts = new ArrayList<>();

            LocalDateTime dateEmprunt = LocalDateTime.now();

            for (int id : ids) {

                Livre livre = trouverParId(id);

                Emprunt emprunt = new Emprunt(
                        emailLecteur,
                        livre.getId(),
                        livre.getTitre(),
                        livre.getAuteur(),
                        dateEmprunt
                );

                nouveauxEmprunts.add(emprunt);
            }

            // Mise à jour de la disponibilité
            for (int id : ids) {

                Livre livre = trouverParId(id);

                livre.setDisponible(false);
            }

            // Enregistrement dans l'historique
            EmpruntDAO empruntDAO = new EmpruntDAO();

            empruntDAO.enregistrerTous(nouveauxEmprunts);

            return true;
        }
    }
}