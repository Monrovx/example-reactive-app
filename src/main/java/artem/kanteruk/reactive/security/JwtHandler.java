package artem.kanteruk.reactive.security;

import artem.kanteruk.reactive.exception.AuthException;
import artem.kanteruk.reactive.exception.UnauthorizedException;
import io.jsonwebtoken.*;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;

public class JwtHandler {
    private final String secret;

    public JwtHandler(String secret) {
        this.secret = secret;
    }

    public Mono<VerificationResult> check(String token) {
        return Mono.just(verify(token))
                .onErrorResume(e -> Mono.error(new UnauthorizedException(e.getMessage())));
    }

    private VerificationResult verify(String token) {
        Claims claims = getClaimsFromToken(token);
        final Date expirationDate = claims.getExpiration();
        if (expirationDate.before(new Date())) {
            throw new AuthException("Token has been expired", "USER_TOKEN_EXPIRED");
        }
        return new VerificationResult(token, claims);
    }

    private Claims getClaimsFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(secret.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseSignedClaims(token).getPayload();
    }

    public static class VerificationResult {
        public Claims claims;
        public String token;

        public VerificationResult(String token, Claims claims) {
            this.token = token;
            this.claims = claims;
        }
    }
}
