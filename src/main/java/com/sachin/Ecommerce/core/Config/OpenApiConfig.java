package com.sachin.Ecommerce.core.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenApiConfig(){
        return new OpenAPI().info(
                new Info().
                        title("Ecommerce API")
                .description("Multi-tenant ecommerce backend")
                .version("1.0")
        );
         }
}
