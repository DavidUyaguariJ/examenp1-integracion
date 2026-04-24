package com.saludvital.clientes;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Mi API",
                version = "1.0",
                description = "API de ejemplo con Spring Boot"
        )
)
public class OpenApiConfig {
}
