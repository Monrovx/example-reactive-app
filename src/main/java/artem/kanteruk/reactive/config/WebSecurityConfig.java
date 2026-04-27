package artem.kanteruk.reactive.config;

import artem.kanteruk.reactive.security.AuthenticationManager;
import artem.kanteruk.reactive.security.BearerTokenServerAuthenticationConverter;
import artem.kanteruk.reactive.security.JwtHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.AuthenticationWebFilter;
import org.springframework.security.web.server.util.matcher.ServerWebExchangeMatchers;
import reactor.core.publisher.Mono;

import static artem.kanteruk.reactive.config.Constant.PUBLIC_ROUTES;
import static org.springframework.http.HttpMethod.OPTIONS;
import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;
import static org.springframework.security.config.web.server.SecurityWebFiltersOrder.AUTHENTICATION;

@Slf4j
@Configuration
@EnableReactiveMethodSecurity
public class WebSecurityConfig {
    @Value("${jwt.secret}")
    private String secret;

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http, AuthenticationManager authenticationManager) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(spec -> spec.pathMatchers(OPTIONS)
                        .permitAll()
                        .pathMatchers(PUBLIC_ROUTES)
                        .permitAll().anyExchange().authenticated()
                )
                .exceptionHandling(spec -> spec.authenticationEntryPoint((swe, e) -> {
                            log.error("In springSecurityFilterChain - unauthorized error {}", e.getMessage());
                            return Mono.fromRunnable(() -> swe.getResponse().setStatusCode(UNAUTHORIZED));
                        }).accessDeniedHandler((swe, e) -> {
                            log.error("In springSecurityFilterChain - access denied {}", e.getMessage());
                            return Mono.fromRunnable(() -> swe.getResponse().setStatusCode(FORBIDDEN));
                        })
                ).addFilterAt(bearerAuthenticationWebFilter(authenticationManager), AUTHENTICATION)
                .build();
    }

    private AuthenticationWebFilter bearerAuthenticationWebFilter(AuthenticationManager authenticationManager) {
        AuthenticationWebFilter authenticationWebFilter = new AuthenticationWebFilter(authenticationManager);
        authenticationWebFilter.setServerAuthenticationConverter(new BearerTokenServerAuthenticationConverter(new JwtHandler(secret)));
        authenticationWebFilter.setRequiresAuthenticationMatcher(ServerWebExchangeMatchers.pathMatchers("/**"));
        return authenticationWebFilter;
    }
}
