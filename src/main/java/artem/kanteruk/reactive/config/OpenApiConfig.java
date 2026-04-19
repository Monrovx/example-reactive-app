package artem.kanteruk.reactive.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Server API documentation")
                        .version("1.0.0")
                        .description("Api documentation for 'Poster' service"))
                .addSecurityItem(new SecurityRequirement().addList("jwt-auth"))
                .components(new Components()
                        .addSecuritySchemes("jwt-auth",
                                new SecurityScheme()
                                        .name("jwt-auth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
