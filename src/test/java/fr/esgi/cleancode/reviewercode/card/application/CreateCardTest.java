package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.InvalidModulePathException;
import fr.esgi.cleancode.reviewercode.card.domain.Level;
import fr.esgi.cleancode.reviewercode.card.domain.Tag;
import fr.esgi.cleancode.reviewercode.metric.domain.InvalidThresholdException;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.UnknownMetricException;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CreateCardTest {

    private static final UserId ALICE = UserId.of("alice");

    private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
    private final CreateCard createCard = new CreateCard(cardRepository, new FixedCurrentUser(ALICE));

    @Test
    void should_create_card_at_level_one_owned_by_current_user() {
        Card card = createCard.handle(command("src/order/OrderService.ts", "CYCLOMATIC_COMPLEXITY", "10"));

        assertThat(card.level()).isEqualTo(Level.LEVEL_1);
        assertThat(card.metric()).isEqualTo(Metric.CYCLOMATIC_COMPLEXITY);
        assertThat(card.owner()).isEqualTo(ALICE);
        assertThat(card.tags()).containsExactlyInAnyOrder(Tag.of("back"), Tag.of("domain"));
        assertThat(cardRepository.findById(card.id())).contains(card);
    }

    @Test
    void should_accept_card_without_tags() {
        Card card = createCard.handle(new CreateCardCommand("a", "TEST_COVERAGE", BigDecimal.ONE, null));

        assertThat(card.tags()).isEmpty();
    }

    @Test
    void should_reject_blank_module() {
        assertThatThrownBy(() -> createCard.handle(command(" ", "TEST_COVERAGE", "80")))
                .isInstanceOf(InvalidModulePathException.class);
    }

    @Test
    void should_reject_unknown_metric() {
        assertThatThrownBy(() -> createCard.handle(command("a", "UNKNOWN", "80")))
                .isInstanceOf(UnknownMetricException.class);
    }

    @Test
    void should_reject_non_positive_threshold() {
        assertThatThrownBy(() -> createCard.handle(command("a", "TEST_COVERAGE", "0")))
                .isInstanceOf(InvalidThresholdException.class);
    }

    private static CreateCardCommand command(String module, String metric, String threshold) {
        return new CreateCardCommand(module, metric, new BigDecimal(threshold), List.of("back", "domain"));
    }
}
