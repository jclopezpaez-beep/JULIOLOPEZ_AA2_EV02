package com.telep.util;

import java.security.MessageDigest;

public class PasswordUtil {

    // GENERA HASH SHA-256
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar hash", e);
        }
    }

    // COMPARA CONTRASEÑA CON EL TEXTO PLANO EN LA BD
    public static boolean checkPassword(String passwordPlano, String hashBD) {
        String hashIngresado = hashPassword(passwordPlano);
        return hashIngresado.equals(hashBD);
    }
}