package com.itx.mobilestore.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mobileStoreOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Mobile Store API")
                .version("1.0")
                .description("API para la prueba frontend ITX: listado de productos, detalle y cesta"));
    }
}