package org.sivaproject.product.swagger.config;



import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

	 @Bean
	     OpenAPI customizeOpenAPI() {
	        final String securitySchemeName = "bearerAuth";
	        return new OpenAPI()
	            .info(new Info()
	                .title("PRODUDUCT API SERVICE") // <-- Set the title here
	                .description("API documentation for my PRODUDUCT SERVICE, including JWT security.") // <-- Add your description here
	                .version("1.0.0") // <-- API version
	                .contact(new Contact()
	                    .name("SIVA")
	                    .email("madala.siva241@gmail.com")
	                   // .url("https://your-website.com")
	                )
	            )
	            .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
	            .components(new Components()
	                .addSecuritySchemes(securitySchemeName,
	                    new SecurityScheme()
	                        .name(securitySchemeName)
	                        .type(SecurityScheme.Type.HTTP)
	                        .scheme("bearer")
	                        .bearerFormat("JWT")));
	    }

}