package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class CardTest {

    private static final UserId OWNER = UserId.of("alice");

    @Test
    void new_card_starts_at_level_one_and_has_never_been_reviewed() {
        Card card = Card.create(OWNER, ModulePath.of("src/order/OrderService.ts"),
                Metric.CYCLOMATIC_COMPLEXITY, Threshold.of(BigDecimal.TEN), Set.of(Tag.of("back")));

        assertThat(card.level()).isEqualTo(Level.LEVEL_1);
        assertThat(card.lastReviewDate()).isEmpty();
        assertThat(card.owner()).isEqualTo(OWNER);
        assertThat(card.tags()).containsExactly(Tag.of("back"));
    }

    @Test
    void cards_are_equal_when_they_share_the_same_identity() {
        Card card = Card.create(OWNER, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(BigDecimal.ONE), Set.of());
        Card other = Card.create(OWNER, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(BigDecimal.ONE), Set.of());

        assertThat(card).isNotEqualTo(other);
        assertThat(card).isEqualTo(card);
    }

    @Test
    void card_belongs_to_its_owner_only() {
        Card card = Card.create(OWNER, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(BigDecimal.ONE), Set.of());

        assertThat(card.isOwnedBy(OWNER)).isTrue();
        assertThat(card.isOwnedBy(UserId.of("bob"))).isFalse();
    }
}
