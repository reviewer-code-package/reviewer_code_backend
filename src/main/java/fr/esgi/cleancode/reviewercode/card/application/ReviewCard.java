package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.CardNotFoundException;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.card.domain.CardReview;
import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.CardNotProposedException;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;

public class ReviewCard {

    private final CardRepository cardRepository;
    private final ReviewSessionRepository sessionRepository;
    private final CurrentUserProvider currentUserProvider;

    public ReviewCard(
            CardRepository cardRepository,
            ReviewSessionRepository sessionRepository,
            CurrentUserProvider currentUserProvider
    ) {
        this.cardRepository = cardRepository;
        this.sessionRepository = sessionRepository;
        this.currentUserProvider = currentUserProvider;
    }

    public CardReview handle(CardId cardId, MeasuredValue measure, Waiver waiver) {
        var owner = currentUserProvider.currentUser();

        Card card = cardRepository.findById(cardId)
                .filter(foundCard -> foundCard.isOwnedBy(owner))
                .orElseThrow(() -> new CardNotFoundException(cardId.toString()));

        ReviewSession session = sessionRepository.findLatestOf(owner)
                .orElseThrow(() -> new CardNotProposedException(cardId));

        var updatedSession = session.recordReviewOf(cardId);
        CardReview review = card.review(measure, waiver, session.date());

        cardRepository.save(review.card());
        sessionRepository.save(updatedSession);

        return review;
    }
}
