package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.CardNotFoundException;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.card.domain.CardReview;
import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.shared.domain.DateProvider;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;

public class ReviewCard {

    private final CardRepository cardRepository;
    private final ReviewSessionRepository sessionRepository;
    private final CurrentUserProvider currentUserProvider;
    private final DateProvider dateProvider;

    public ReviewCard(
            CardRepository cardRepository,
            ReviewSessionRepository sessionRepository,
            CurrentUserProvider currentUserProvider,
            DateProvider dateProvider
    ) {
        this.cardRepository = cardRepository;
        this.sessionRepository = sessionRepository;
        this.currentUserProvider = currentUserProvider;
        this.dateProvider = dateProvider;
    }

    public CardReview handle(CardId cardId, MeasuredValue measure, Waiver waiver) {
        var owner = currentUserProvider.currentUser();

        Card card = cardRepository.findById(cardId)
                .filter(foundCard -> foundCard.isOwnedBy(owner))
                .orElseThrow(() -> new CardNotFoundException(cardId.toString()));

        var session = sessionRepository.findLatestOf(owner)
                .orElseThrow();

        var updatedSession = session.recordReviewOf(cardId);
        CardReview review = card.review(measure, waiver, dateProvider.today());

        cardRepository.save(review.card());
        sessionRepository.save(updatedSession);

        return review;
    }
}
