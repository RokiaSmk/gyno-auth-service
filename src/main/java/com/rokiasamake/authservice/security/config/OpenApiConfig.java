package com.rokiasamake.authservice.security.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;

@Configuration
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig {

    @Bean
    public OpenAPI sheWinsOpenAPI() {

        return new OpenAPI()

                .info(
                        new Info()

                                .title("🌸 SheWins Platform API")

                                .version("1.0.0")

                                .description("""
                                        
                                        Plateforme intelligente de suivi gynécologique basée sur une architecture microservices.
                                        
                                        Ce microservice assure l'authentification et la gestion des membres de la plateforme.
                                        
                                        Fonctionnalités principales :
                                        
                                        • Inscription des utilisatrices
                                        • Authentification sécurisée (JWT)
                                        • Connexion des membres
                                        • Consultation du profil du membre authentifié
                                        • Communication interne avec les autres microservices
                                        
                                        """)

                                .contact(

                                        new Contact()

                                                .name("Rokia Ba Samaké")
                                                .email("rsamake96@gmail.com")

                                )

                                .license(

                                        new License()

                                                .name("Projet académique - Master 2 ISI")
                                                .url("https://esmt.sn")

                                )


                )

                .servers(
                        List.of(
                                new Server()
                                        .url("/")
                                        .description("API Gateway")
                        )
                )

                .externalDocs(

                        new ExternalDocumentation()

                                .description("""
                                        Mémoire de Master 2
                                        
                                        Conception et développement de SheWins :
                                        une plateforme intelligente de suivi gynécologique
                                        basée sur une architecture microservices.
                                        """)

                );

    }

}