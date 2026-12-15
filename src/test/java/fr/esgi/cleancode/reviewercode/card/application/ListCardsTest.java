package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.card.domain.Tag;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class ListCardsTest {

    private static final UserId ALICE = UserId.of("alice");

    private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
    private final ListCards listCards = new ListCards(cardRepository, new FixedCurrentUser(ALICE));

    private final Card backCard = cardRepository.save(card(ALICE, "back"));
    private final Card frontCard = cardRepository.save(card(ALICE, "front"));
    private final Card bobCard = cardRepository.save(card(UserId.of("bob"), "back"));

    @Test
    void should_list_all_cards_of_current_user_without_filter() {
        assertThat(listCards.handle(List.of())).containsExactlyInAnyOrder(backCard, frontCard);
    }

    @Test
    void should_treat_missing_filter_as_no_filter() {
        assertThat(listCards.handle(null)).containsExactlyInAnyOrder(backCard, frontCard);
    }

    @Test
    void should_list_only_cards_having_one_of_the_requested_tags() {
        assertThat(listCards.handle(List.of("back"))).containsExactly(backCard);
        assertThat(listCards.handle(List.of("back", "front"))).containsExactlyInAnyOrder(backCard, frontCard);
    }

    @Test
    void should_never_list_cards_of_other_users() {
        assertThat(listCards.handle(List.of("back"))).doesNotContain(bobCard);
    }

    private static Card card(UserId owner, String... tags) {
        Set<Tag> cardTags = Arrays.stream(tags).map(Tag::of).collect(Collectors.toSet());
        return Card.create(owner, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(BigDecimal.ONE), cardTags);
    }
}
