// OpenApiConfig.java

package com.nutriflow.nutriflow_backend.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI nutriflowOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("NutriFlow API")
                        .description(
                                "API REST del sistema NutriFlow para la gestión "
                                        + "de rutinas fitness, planes alimenticios, "
                                        + "seguimiento nutricional y análisis de alimentos "
                                        + "mediante inteligencia artificial."
                        )
                        .version("1.0.0")

                        .contact(new Contact()
                                .name("Juancarlos Vergara")
                                .email("juancarlos@example.com")
                        )

                        .license(new License()
                                .name("Open Source")
                                .url("https://opensource.org/licenses/MIT")
                        )
                )

                .externalDocs(new ExternalDocumentation()
                        .description("Documentación del proyecto NutriFlow")
                        .url("https://github.com/")
                );
    }
}