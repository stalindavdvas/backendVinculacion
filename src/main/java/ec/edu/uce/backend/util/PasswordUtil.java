package ec.edu.uce.backend.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static String encodePassword(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }

    // Método main para encriptar contraseñas manualmente si es necesario
    public static void main(String[] args) {
        String password = "tucontraseñaaquí";
        String encoded = encodePassword(password);
        System.out.println("Contraseña original: " + password);
        System.out.println("Contraseña encriptada: " + encoded);
        System.out.println("Verificación: " + matches(password, encoded));
    }
}