package eva.dev.dao;

import eva.dev.model.Emprunt;

import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {

    // Stockage des emprunts en mémoire
    private static final List<Emprunt> emprunts =
            new ArrayList<>();

    // Enregistrer les emprunts
    public void enregistrerTous(List<Emprunt> nouveauxEmprunts) {

        synchronized (emprunts) {
            emprunts.addAll(nouveauxEmprunts);
        }
    }

    // Récupérer les emprunts d'un lecteur
    public List<Emprunt> trouverParEmail(String email) {

        List<Emprunt> resultat = new ArrayList<>();

        synchronized (emprunts) {

            for (Emprunt emprunt : emprunts) {

                if (emprunt.getEmailLecteur().equals(email)) {
                    resultat.add(emprunt);
                }
            }
        }

        return resultat;
    }
}