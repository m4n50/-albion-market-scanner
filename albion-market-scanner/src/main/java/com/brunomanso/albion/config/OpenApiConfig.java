package com.brunomanso.albion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI(){

        return new OpenAPI()
                .info(
                    new Info()
                            .title("Albion Market Scanner API")
                            .version("1.0.0")
                            .description(
                                    "Searches profitable trade routes between Albion Online cities"
                            )
                );
    }

}
