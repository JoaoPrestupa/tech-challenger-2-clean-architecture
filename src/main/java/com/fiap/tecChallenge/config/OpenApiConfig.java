package com.fiap.tecChallenge.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {

    public OpenAPI techChallange(){
        return new OpenAPI()
                .info(
                  new Info().title("Tech Challenge")
                          .description("Tech Challenge fase 2, API REST para gerenciamento de restaurante e cardapio")
                          .version("v1.0")
                          .license(new License().name("Apache 2.0")).description("https://github.com/HenriqueAlve")
                );
    }
}
