package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class TagFilterTest {

    private final Card backDomainCard = Card.create(UserId.of("alice"), ModulePath.of("a"), Metric.TEST_COVERAGE,
            Threshold.of(BigDecimal.ONE), Set.of(Tag.of("back"), Tag.of("domain")));

    @Test
    void empty_filter_matches_every_card() {
        assertThat(TagFilter.none().matches(backDomainCard)).isTrue();
    }

    @Test
    void filter_matches_card_having_at_least_one_of_the_tags() {
        assertThat(TagFilter.anyOf(Set.of(Tag.of("front"), Tag.of("domain"))).matches(backDomainCard)).isTrue();
    }

    @Test
    void filter_rejects_card_having_none_of_the_tags() {
        assertThat(TagFilter.anyOf(Set.of(Tag.of("front"))).matches(backDomainCard)).isFalse();
    }
}
