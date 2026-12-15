package fr.esgi.cleancode.reviewercode.card.adapters.out;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryCardRepository implements CardRepository {

    private final Map<CardId, Card> cards = new ConcurrentHashMap<>();

    @Override
    public Card save(Card card) {
        cards.put(card.id(), card);
        return card;
    }

    @Override
    public Optional<Card> findById(CardId id) {
        return Optional.ofNullable(cards.get(id));
    }

    @Override
    public List<Card> findAllOwnedBy(UserId owner) {
        return cards.values().stream()
                .filter(card -> card.isOwnedBy(owner))
                .toList();
    }
}
