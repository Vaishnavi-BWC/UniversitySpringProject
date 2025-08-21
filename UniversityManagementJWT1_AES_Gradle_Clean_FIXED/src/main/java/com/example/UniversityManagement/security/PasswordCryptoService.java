package com.example.UniversityManagement.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES-GCM password encryption/decryption.
 * Format stored: "gcm::<base64IV>::<base64Ciphertext>"
 */
@Service
public class PasswordCryptoService {

    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int IV_LENGTH_BYTES = 12; // 96-bit nonce recommended for GCM
    private static final int TAG_LENGTH_BITS = 128;

    private final byte[] keyBytes;
    private final SecureRandom secureRandom = new SecureRandom();

    public PasswordCryptoService(@Value("${app.crypto.secret}") String base64Key) {
        this.keyBytes = Base64.getDecoder().decode(base64Key);
        if (this.keyBytes.length != 32) {
            throw new IllegalArgumentException("app.crypto.secret must be a 256-bit Base64 key (32 bytes).");
        }
    }

    private SecretKey getKey() {
        return new SecretKeySpec(keyBytes, "AES");
    }

    public String encrypt(String plaintext) {
        try {
            byte[] iv = new byte[IV_LENGTH_BYTES];
            secureRandom.nextBytes(iv);

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec spec = new GCMParameterSpec(TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.ENCRYPT_MODE, getKey(), spec);
            byte[] ct = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

            return "gcm::" + Base64.getEncoder().encodeToString(iv) + "::" + Base64.getEncoder().encodeToString(ct);
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed", e);
        }
    }

    public String decrypt(String token) {
        try {
            if (token == null) return null;
            if (!token.startsWith("gcm::")) {
                // Not our format; treat as plain text
                return token;
            }
            String[] parts = token.split("::");
            if (parts.length != 3) throw new IllegalArgumentException("Invalid GCM token format");
            byte[] iv = Base64.getDecoder().decode(parts[1]);
            byte[] ct = Base64.getDecoder().decode(parts[2]);

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec spec = new GCMParameterSpec(TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.DECRYPT_MODE, getKey(), spec);
            byte[] pt = cipher.doFinal(ct);
            return new String(pt, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }

    /** Compare raw password against stored (encrypted or legacy plain). */
    public boolean matches(String rawPassword, String stored) {
        try {
            String storedPlain = decrypt(stored);
            return rawPassword != null && rawPassword.equals(storedPlain);
        } catch (RuntimeException ex) {
            return false;
        }
    }
}
