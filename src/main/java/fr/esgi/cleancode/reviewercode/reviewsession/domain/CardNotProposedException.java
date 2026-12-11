package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class CardNotProposedException extends DomainValidationException {

    public CardNotProposedException(Object cardId) {
        super("Card " + cardId + " is not proposed in the current review session");
    }
}
