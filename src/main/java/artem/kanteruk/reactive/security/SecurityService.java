package artem.kanteruk.reactive.security;

import artem.kanteruk.reactive.entity.UserEntity;
import artem.kanteruk.reactive.exception.AuthException;
import artem.kanteruk.reactive.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.*;

@Component
@RequiredArgsConstructor
public class SecurityService {

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private Integer expirationInSeconds;
    @Value("${jwt.issuer}")
    private String issuer;

    private final PasswordEncoder encoder;
    private final UserService userService;

    private TokenDetails generateToken(UserEntity user) {
        Map<String, Object> claims = Map.of(
                "role", user.getRole(),
                "username", user.getUsername()
        );
        return generateToken(claims, user.getId().toString());
    }

    private TokenDetails generateToken(Map<String, Object> claims, String subject) {
        long expirationTime = expirationInSeconds * 1000L;
        Date expiration = new Date(new Date().getTime() + expirationTime);
        return generateToken(expiration, claims, subject);
    }

    private TokenDetails generateToken(Date expirationDate, Map<String, Object> claims, String subject) {
        Date createdDate = new Date();
        String token = Jwts.builder()
                .setClaims(claims)
                .setIssuer(issuer)
                .setSubject(subject)
                .setIssuedAt(createdDate)
                .setExpiration(expirationDate)
                .setId(UUID.randomUUID().toString())
                .signWith(SignatureAlgorithm.HS256, secret.getBytes(StandardCharsets.UTF_8))
                .compact();

        return TokenDetails.builder()
                .token(token)
                .issuedAt(createdDate)
                .expiresAt(expirationDate)
                .build();
    }

    public Mono<TokenDetails> authenticate(String username, String password) {
        return userService.getUserByUsername(username)
                .flatMap(userEntity -> {
                    if (!userEntity.isEnabled()) {
                        return Mono.error(new AuthException("Account is disabled", "USER_ACCOUNT_DISABLED"));
                    } else if (!encoder.matches(password, userEntity.getPassword())) {
                        return Mono.error(new AuthException("Wrong password", "USER_WRONG_PASSWORD"));
                    } else {
                        return Mono.just(generateToken(userEntity)
                                .toBuilder()
                                .userId(userEntity.getId())
                                .build());
                    }
                }).switchIfEmpty(Mono.error(new UsernameNotFoundException(username)));
    }
}
