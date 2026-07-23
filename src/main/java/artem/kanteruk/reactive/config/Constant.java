package artem.kanteruk.reactive.config;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constant {

    public static final String[] PUBLIC_ROUTES = {
            "/v1/auth/register", "/v1/auth/login", "**/api-docs", "/swagger-ui/**", "**/swagger-ui.html",
            "/webjars/**", "/actuator/**"
    };
}
