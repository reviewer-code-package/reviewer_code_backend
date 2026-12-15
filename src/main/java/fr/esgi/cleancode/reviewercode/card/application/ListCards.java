package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.card.domain.Tag;
import fr.esgi.cleancode.reviewercode.card.domain.TagFilter;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;

import java.util.List;
import java.util.stream.Collectors;

public class ListCards {

    private final CardRepository cardRepository;
    private final CurrentUserProvider currentUserProvider;

    public ListCards(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        this.cardRepository = cardRepository;
        this.currentUserProvider = currentUserProvider;
    }

    public List<Card> handle(List<String> tags) {
        TagFilter filter = toFilter(tags);
        return cardRepository.findAllOwnedBy(currentUserProvider.currentUser()).stream()
                .filter(filter::matches)
                .toList();
    }

    private static TagFilter toFilter(List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return TagFilter.none();
        }
        return TagFilter.anyOf(tags.stream().map(Tag::of).collect(Collectors.toSet()));
    }
}
