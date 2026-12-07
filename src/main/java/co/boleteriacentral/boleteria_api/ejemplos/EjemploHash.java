package co.boleteriacentral.boleteria_api.ejemplos;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EjemploHash {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String hash = encoder.encode("girasol2026");
        String otroHash = encoder.encode("girasol2026");

        System.out.println("Hash 1:        " + hash);
        System.out.println("Hash 2:        " + otroHash);
        System.out.println("¿Iguales?      " + hash.equals(otroHash));
        System.out.println("¿girasol2026?  " + encoder.matches("girasol2026", hash));
        System.out.println("¿Girasol2026?  " + encoder.matches("Girasol2026", hash));
    }
}
