package com.test.webhookapp.app;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class StartupRunner {

    @Bean
    public ApplicationRunner runner(WebClient client) {
        return args -> {
            Flow flow = new Flow(client);
            flow.execute();
        };
    }

    @Bean
    public WebClient client() {
        return WebClient.builder().build();
    }
}
