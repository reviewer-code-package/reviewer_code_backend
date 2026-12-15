package fr.esgi.cleancode.reviewercode.metric.adapters.config;

import fr.esgi.cleancode.reviewercode.metric.application.ListMetrics;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    public ListMetrics listMetrics() {
        return new ListMetrics();
    }
}
