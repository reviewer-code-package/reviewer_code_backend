package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.card.domain.Tag;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class CreateCard {

    private final CardRepository cardRepository;
    private final CurrentUserProvider currentUserProvider;

    public CreateCard(CardRepository cardRepository, CurrentUserProvider currentUserProvider) {
        this.cardRepository = cardRepository;
        this.currentUserProvider = currentUserProvider;
    }

    public Card handle(CreateCardCommand command) {
        Card card = Card.create(
                currentUserProvider.currentUser(),
                ModulePath.of(command.module()),
                Metric.fromCode(command.metric()),
                Threshold.of(command.threshold()),
                toTags(command));
        return cardRepository.save(card);
    }

    private static Set<Tag> toTags(CreateCardCommand command) {
        return command.tags().stream()
                .map(Tag::of)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
