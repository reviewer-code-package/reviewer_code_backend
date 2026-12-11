package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class CardAlreadyReviewedException extends DomainValidationException {

    public CardAlreadyReviewedException(Object cardId) {
        super("Card " + cardId + " has already been reviewed in the current review session");
    }
}
