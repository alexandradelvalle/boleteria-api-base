package co.boleteriacentral.boleteria_api.ejemplos;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class EjemploToken {

    public static void main(String[] args) {
        String secreto = "una-clave-de-ejemplo-con-mas-de-32-caracteres";
        SecretKey llave = new SecretKeySpec(secreto.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        JwtEncoder fabricante = NimbusJwtEncoder.withSecretKey(llave).build();
        JwtDecoder revisor = NimbusJwtDecoder.withSecretKey(llave).build();

        Instant ahora = Instant.now();
        JwtClaimsSet datos = JwtClaimsSet.builder()
                .subject("sofia@correo.co")
                .claim("zona", "GENERAL")
                .issuedAt(ahora)
                .expiresAt(ahora.plus(5, ChronoUnit.MINUTES))
                .build();
        String token = fabricante.encode(JwtEncoderParameters.from(datos)).getTokenValue();
        System.out.println("Token: " + token);

        Jwt revisado = revisor.decode(token);
        System.out.println("Es de: " + revisado.getSubject() + " · zona " + revisado.getClaimAsString("zona"));

        String alterado = token.substring(0, token.length() - 3) + "abc";
        try {
            revisor.decode(alterado);
        } catch (JwtException e) {
            System.out.println("Token alterado: " + e.getMessage());
        }
    }
}
