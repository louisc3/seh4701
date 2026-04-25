package com.evseminar.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility class for SHA-256 password hashing.
 * Converts plain-text passwords into 64-character hex-encoded hash strings
 * before storing them in the database.
 */
public class SHA256Util {

    /**
     * Hash a plain-text password using SHA-256.
     *
     * @param plainText the raw password entered by the user
     * @return 64-character lowercase hexadecimal hash string
     */
    public static String hash(String plainText) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(
                    plainText.getBytes(StandardCharsets.UTF_8));
            // Convert byte array to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    /**
     * Verify a plain-text password against a stored SHA-256 hash.
     *
     * @param plainText  the raw password entered by the user
     * @param storedHash the SHA-256 hash stored in the database
     * @return true if the password matches the hash
     */
    public static boolean verify(String plainText, String storedHash) {
        return hash(plainText).equals(storedHash);
    }
}
