package fr.esgi.cleancode.reviewercode.card.adapters.config;

import fr.esgi.cleancode.reviewercode.card.application.CreateCard;
import fr.esgi.cleancode.reviewercode.card.application.CurrentUserCards;
import fr.esgi.cleancode.reviewercode.card.application.ListCards;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import fr.esgi.cleancode.reviewercode.card.application.ReviewCard;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.shared.domain.DateProvider;

@Configuration
public class CardConfiguration {

    @Bean
    public CreateCard createCard(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        return new CreateCard(cardRepository, currentUserProvider);
    }

    @Bean
    public ListCards listCards(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        return new ListCards(cardRepository, currentUserProvider);
    }

    @Bean
    public CurrentUserCards currentUserCards(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        return new CurrentUserCards(cardRepository, currentUserProvider);
    }
    
    @Bean
    public ReviewCard reviewCard(
            CardRepository cardRepository,
            ReviewSessionRepository reviewSessionRepository,
            CurrentUserProvider currentUserProvider,
            DateProvider dateProvider) {

        return new ReviewCard(
                cardRepository,
                reviewSessionRepository,
                currentUserProvider,
                dateProvider);
    }

}
