package eva.dev.dao;

import eva.dev.model.Lecteur;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LecteurDAO {

        // Stockage des lecteurs en mémoire
        private static final Map<String, Lecteur> lecteurs =
                new ConcurrentHashMap<>();

        // Ajouter un lecteur
        public boolean ajouter(Lecteur lecteur) {
            return lecteurs.putIfAbsent(
                    lecteur.getEmail(), lecteur
            ) == null;
        }

        // Vérifier si un email existe
        public boolean emailExiste(String email) {
            return lecteurs.containsKey(email);
        }

        // Rechercher un lecteur par email
        public Lecteur trouverParEmail(String email) {
            return lecteurs.get(email);
        }

        // Vérifier les identifiants
        public Lecteur authentifier(String email, String motDePasse) {

            Lecteur lecteur = trouverParEmail(email);

            if (lecteur != null &&
                    lecteur.getMotDePasse().equals(motDePasse)) {
                return lecteur;
            }

            return null;
        }
    }

