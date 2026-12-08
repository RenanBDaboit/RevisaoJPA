package br.com.daboitsky.revisaoJPA.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;

public class OpenConfig {
    @Bean
    public OpenAPI OpenConfigAPI () {
        return new OpenAPI().info(new Info().title("Bla bla bla").description("Bla bla bla"));
    }
}
