package R5A05.API.Auth;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;

@Component
public class TokenValidator {

    private final SecretKey cleSecrete;

    public TokenValidator(@Value("${jwt.secret}") String secret) {
        this.cleSecrete = Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String validateToken(String token) {

        try {
            return Jwts.parser()
                    .verifyWith(cleSecrete)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();

        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
}