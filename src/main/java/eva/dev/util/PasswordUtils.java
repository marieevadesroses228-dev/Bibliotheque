package eva.dev.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.GeneralSecurityException;
import java.util.Base64;

public class PasswordUtils {

    private static final int ITERATIONS = 600_000;
    private static final int KEY_LENGTH = 256;

    // Générer un hash avec un salt aléatoire
    public static String hasher(String motDePasse) {

        byte[] salt = new byte[16];

        new SecureRandom().nextBytes(salt);

        byte[] hash = calculerHash(motDePasse, salt);

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    // Vérifier le mot de passe
    public static boolean verifier(String motDePasse,
                                   String valeurStockee) {

        if (motDePasse == null || valeurStockee == null) {
            return false;
        }

        try {

            String[] parties = valeurStockee.split(":");

            if (parties.length != 2) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parties[0]);

            byte[] hashStocke =
                    Base64.getDecoder().decode(parties[1]);

            byte[] hashCalcule = calculerHash(motDePasse, salt);

            return MessageDigest.isEqual(hashStocke, hashCalcule);

        } catch (IllegalArgumentException e) {

            return false;
        }
    }

    // Calcul PBKDF2
    private static byte[] calculerHash(String motDePasse,
                                       byte[] salt) {

        PBEKeySpec spec = new PBEKeySpec(
                motDePasse.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            return factory.generateSecret(spec).getEncoded();

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException(
                    "Erreur de hachage du mot de passe", e
            );

        } finally {

            spec.clearPassword();
        }
    }
}