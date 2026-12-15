package com.manan.whatsapp.message.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI whatsappAPISwaggerConfig() {

		return new OpenAPI().info(new Info().title("WhatsApp Message Service API")
				.description("Local messaging service API").version("1.0.0"));

	}

}
