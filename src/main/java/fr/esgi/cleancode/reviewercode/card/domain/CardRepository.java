package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.util.List;
import java.util.Optional;

public interface CardRepository {

    Card save(Card card);

    Optional<Card> findById(CardId id);

    List<Card> findAllOwnedBy(UserId owner);
}
