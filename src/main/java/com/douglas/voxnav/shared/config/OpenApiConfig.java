package com.douglas.voxnav.shared.config;

import com.douglas.voxnav.shared.constants.ApplicationConstants;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI voxNavOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title(ApplicationConstants.API_TITLE)
                        .description("REST API foundation for guided voice tutorials")
                        .version(ApplicationConstants.API_VERSION)
                        .contact(new Contact().name("Douglas"))
                        .license(new License().name("Proprietary")));
    }
}
