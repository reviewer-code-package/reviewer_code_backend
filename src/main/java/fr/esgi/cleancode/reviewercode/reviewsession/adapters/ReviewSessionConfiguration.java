package fr.esgi.cleancode.reviewercode.reviewsession.adapters;

import fr.esgi.cleancode.reviewercode.card.application.CurrentUserCards;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.reviewsession.application.StartReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.shared.domain.DateProvider;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReviewSessionConfiguration {

    @Bean
    public StartReviewSession startReviewSession(CardRepository cardRepository,
                                                 ReviewSessionRepository reviewSessionRepository,
                                                 CurrentUserProvider currentUserProvider,
                                                 DateProvider dateProvider) {
        return new StartReviewSession(cardRepository, reviewSessionRepository, currentUserProvider, dateProvider);
    }
}
