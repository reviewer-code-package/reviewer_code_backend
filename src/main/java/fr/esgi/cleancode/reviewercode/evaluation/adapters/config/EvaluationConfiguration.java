package fr.esgi.cleancode.reviewercode.evaluation.adapters.config;

import fr.esgi.cleancode.reviewercode.card.application.CurrentUserCards;
import fr.esgi.cleancode.reviewercode.evaluation.application.EvaluateMeasure;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EvaluationConfiguration {

    @Bean
    public EvaluateMeasure evaluateMeasure(CurrentUserCards currentUserCards) {
        return new EvaluateMeasure(currentUserCards);
    }
}
