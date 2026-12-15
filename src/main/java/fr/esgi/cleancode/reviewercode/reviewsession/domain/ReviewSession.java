package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record ReviewSession(UserId owner, LocalDate date, List<CardId> proposedCards, Set<CardId> reviewedCards) {

    public ReviewSession {
        proposedCards = List.copyOf(proposedCards);
        reviewedCards = Set.copyOf(reviewedCards);
    }

    public static ReviewSession start(UserId owner, LocalDate date, List<Card> dueCards) {
        return new ReviewSession(owner, date, dueCards.stream().map(Card::id).toList(), Set.of());
    }

    public ReviewSession recordReviewOf(CardId cardId) {
        if (!proposedCards.contains(cardId)) {
            throw new CardNotProposedException(cardId);
        }
        if (hasReviewed(cardId)) {
            throw new CardAlreadyReviewedException(cardId);
        }
        Set<CardId> reviewed = new HashSet<>(reviewedCards);
        reviewed.add(cardId);
        return new ReviewSession(owner, date, proposedCards, reviewed);
    }

    public boolean hasReviewed(CardId cardId) {
        return reviewedCards.contains(cardId);
    }
}
