package com.areyoudifferent.areYouDiferentApi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
	
	@Bean
	public RestClient restClient() {
	    return RestClient.create();
	}
	
	@Bean
	public RestClient restClientLlm() {
	    return RestClient.builder().baseUrl("https://generativelanguage.googleapis.com").build();
	}
}
