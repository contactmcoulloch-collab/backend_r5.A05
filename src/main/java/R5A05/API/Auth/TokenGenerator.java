package R5A05.API.Auth;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class TokenGenerator {

    private final SecretKey cleSecrete;

    public TokenGenerator(@Value("${jwt.secret}") String secret) {
        this.cleSecrete = Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateToken(UserDetails userDetails) {

        Date maintenant = new Date();
        Date expiration = new Date(maintenant.getTime() + 3600000);

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(maintenant)
                .expiration(expiration)
                .signWith(cleSecrete)
                .compact();
    }
}
