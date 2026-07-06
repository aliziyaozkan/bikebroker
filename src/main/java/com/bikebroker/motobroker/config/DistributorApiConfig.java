package com.bikebroker.motobroker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class DistributorApiConfig {

    @Bean
    public RestClient bajajRestClient() {
        return RestClient.builder()
                .baseUrl("https://api.mock-bajaj-distributor.com")
                .defaultHeader("ZIYA-API-KEY", "ZIYAS-SECRET-KEY")
                .build();
    }
}