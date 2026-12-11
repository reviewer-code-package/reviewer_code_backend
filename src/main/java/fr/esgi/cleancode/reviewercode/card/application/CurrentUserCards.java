package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.CardNotFoundException;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

public class CurrentUserCards {

    private final CardRepository cardRepository;
    private final CurrentUserProvider currentUserProvider;

    public CurrentUserCards(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        this.cardRepository = cardRepository;
        this.currentUserProvider = currentUserProvider;
    }

    public UserId currentUser() {
        return currentUserProvider.currentUser();
    }

    public Card get(String cardId) {
        UserId currentUser = currentUser();
        return cardRepository.findById(CardId.parse(cardId))
                .filter(card -> card.isOwnedBy(currentUser))
                .orElseThrow(() -> new CardNotFoundException(cardId));
    }

    public Card save(Card card) {
        return cardRepository.save(card);
    }
}
