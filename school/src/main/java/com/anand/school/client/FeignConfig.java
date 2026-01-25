package com.anand.school.client;

import feign.Capability;
import feign.micrometer.MicrometerObservationCapability;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import feign.Logger;

@Configuration
public class FeignConfig {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL; // Log the request/response headers, body, and metadata.
    }

    @Bean
    public Capability capability(ObservationRegistry registry) {
        return new MicrometerObservationCapability(registry);
    }
}
