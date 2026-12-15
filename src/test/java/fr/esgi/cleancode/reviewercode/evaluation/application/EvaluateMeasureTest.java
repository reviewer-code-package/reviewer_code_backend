package fr.esgi.cleancode.reviewercode.evaluation.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.application.CurrentUserCards;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardNotFoundException;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.evaluation.domain.Conformity;
import fr.esgi.cleancode.reviewercode.evaluation.domain.Evaluation;
import fr.esgi.cleancode.reviewercode.metric.domain.InvalidMeasureException;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EvaluateMeasureTest {

    private static final UserId ALICE = UserId.of("alice");

    private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
    private final EvaluateMeasure evaluateMeasure = new EvaluateMeasure(new CurrentUserCards(cardRepository, new FixedCurrentUser(ALICE)));

    @Test
    void should_evaluate_measure_against_card_threshold_without_changing_the_card() {
        Card card = cardRepository.save(complexityCard(ALICE));

        Evaluation evaluation = evaluateMeasure.handle(card.id().toString(), new BigDecimal("12"));

        assertThat(evaluation.conformity()).isEqualTo(Conformity.MINOR_DEVIATION);
        assertThat(cardRepository.findById(card.id())).contains(card);
        assertThat(cardRepository.findById(card.id()).orElseThrow().level()).isEqualTo(card.level());
    }

    @Test
    void should_reject_negative_measure() {
        Card card = cardRepository.save(complexityCard(ALICE));

        assertThatThrownBy(() -> evaluateMeasure.handle(card.id().toString(), new BigDecimal("-1")))
                .isInstanceOf(InvalidMeasureException.class);
    }

    @Test
    void should_not_find_unknown_card() {
        assertThatThrownBy(() -> evaluateMeasure.handle(UUID.randomUUID().toString(), BigDecimal.ONE))
                .isInstanceOf(CardNotFoundException.class);
    }

    @Test
    void should_not_find_card_of_another_user() {
        Card bobCard = cardRepository.save(complexityCard(UserId.of("bob")));

        assertThatThrownBy(() -> evaluateMeasure.handle(bobCard.id().toString(), BigDecimal.ONE))
                .isInstanceOf(CardNotFoundException.class);
    }

    private static Card complexityCard(UserId owner) {
        return Card.create(owner, ModulePath.of("a"), Metric.CYCLOMATIC_COMPLEXITY, Threshold.of(BigDecimal.TEN), Set.of());
    }
}
