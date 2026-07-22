package pt.joaoccosta.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Caixa Associação API")
                        .version("1.0.0")
                        .description("REST API para gestão de caixa e eventos de associações. " +
                                "Suporta gestão de categorias, produtos e criação de vendas rápidas durante eventos.")
                        .contact(new Contact()
                                .name("João Costa")
                                .email("joao@example.com"))
                        .license(new License()
                                .name("Internal Use")
                                .url("https://example.com")));
    }
}
