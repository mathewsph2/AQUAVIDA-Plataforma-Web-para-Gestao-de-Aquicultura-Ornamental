package br.com.matheus.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

public final class PasswordUtils {

    private static final String PREFIX = "PBKDF2";
    private static final String SEPARATOR = "\\$";
    private static final int ITERATIONS = 65536;
    private static final int SALT_SIZE = 16;
    private static final int HASH_SIZE = 32;

    private PasswordUtils() {
    }

    // 👉 Gera o hash da senha
    public static String hashPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.isBlank()) {
            throw new IllegalArgumentException("Senha inválida para gerar hash.");
        }

        byte[] salt = new byte[SALT_SIZE];
        new SecureRandom().nextBytes(salt);
        byte[] hash = deriveHash(plainPassword.toCharArray(), salt, ITERATIONS, HASH_SIZE);

        return PREFIX + "$" + ITERATIONS + "$" +
                Base64.getEncoder().encodeToString(salt) + "$" +
                Base64.getEncoder().encodeToString(hash);
    }

    // 👉 Verifica se a senha digitada corresponde ao hash armazenado
    public static boolean verifyPassword(String plainPassword, String storedPassword) {
        if (plainPassword == null || storedPassword == null) {
            return false;
        }

        if (!isHashedFormat(storedPassword)) {
            return plainPassword.equals(storedPassword);
        }

        try {
            String[] parts = storedPassword.split(SEPARATOR);
            int iterations = Integer.parseInt(parts[1]);
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[3]);

            byte[] computedHash =
                    deriveHash(plainPassword.toCharArray(), salt, iterations, expectedHash.length);

            return MessageDigest.isEqual(expectedHash, computedHash);
        } catch (RuntimeException ex) {
            return false;
        }
    }

    // 👉 Verifica se o valor está no formato esperado
    public static boolean isHashedFormat(String value) {
        if (value == null) {
            return false;
        }
        String[] parts = value.split(SEPARATOR);
        return parts.length == 4 && PREFIX.equals(parts[0]);
    }

    // 👉 Função interna para derivar o hash
    private static byte[] deriveHash(char[] password, byte[] salt, int iterations, int hashSize) {
        try {
            KeySpec spec = new PBEKeySpec(password, salt, iterations, hashSize * 8);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return factory.generateSecret(spec).getEncoded();
        } catch (Exception ex) {
            throw new IllegalStateException("Falha ao processar senha.", ex);
        }
    }
}
