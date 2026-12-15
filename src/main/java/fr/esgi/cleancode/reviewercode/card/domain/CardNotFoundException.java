package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainNotFoundException;

public class CardNotFoundException extends DomainNotFoundException {

    public CardNotFoundException(String cardId) {
        super("Card not found: " + cardId);
    }
}
