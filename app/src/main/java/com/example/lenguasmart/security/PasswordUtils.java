package com.example.lenguasmart.security;

import android.util.Base64;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordUtils {

    private static final int ITERACIONES = 120000;
    private static final int LONGITUD_HASH = 256;

    private PasswordUtils() {
    }

    public static String generarSalt() {
        byte[] salt = new byte[16];

        new SecureRandom().nextBytes(salt);

        return Base64.encodeToString(
                salt,
                Base64.NO_WRAP
        );
    }

    public static String generarHash(
            String contrasena,
            String saltBase64
    ) throws GeneralSecurityException {

        if (contrasena == null || contrasena.isEmpty()
                || saltBase64 == null || saltBase64.isEmpty()) {
            throw new GeneralSecurityException(
                    "La contraseña o el salt están vacíos."
            );
        }

        byte[] salt;

        try {
            salt = Base64.decode(
                    saltBase64,
                    Base64.NO_WRAP
            );
        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException(
                    "El salt no tiene un formato válido.",
                    e
            );
        }

        PBEKeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                ITERACIONES,
                LONGITUD_HASH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hash = factory
                    .generateSecret(spec)
                    .getEncoded();

            return Base64.encodeToString(
                    hash,
                    Base64.NO_WRAP
            );

        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verificar(
            String contrasena,
            String salt,
            String hashGuardado
    ) throws GeneralSecurityException {

        if (contrasena == null || salt == null
                || hashGuardado == null
                || hashGuardado.isEmpty()) {
            return false;
        }

        String hashCalculado = generarHash(
                contrasena,
                salt
        );

        try {
            byte[] esperado = Base64.decode(
                    hashGuardado,
                    Base64.NO_WRAP
            );

            byte[] calculado = Base64.decode(
                    hashCalculado,
                    Base64.NO_WRAP
            );

            return MessageDigest.isEqual(
                    esperado,
                    calculado
            );

        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException(
                    "El hash guardado no tiene un formato válido.",
                    e
            );
        }
    }
}
