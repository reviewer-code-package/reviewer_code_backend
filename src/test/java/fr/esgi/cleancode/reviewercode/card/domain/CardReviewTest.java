package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Conformity;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CardReviewTest {

    private static final LocalDate DAY_1 = LocalDate.of(2026, 1, 1);

    private final Card complexityCard = Card.create(UserId.of("alice"), ModulePath.of("a"),
            Metric.CYCLOMATIC_COMPLEXITY, Threshold.of(BigDecimal.TEN), Set.of());

    @Nested
    class Review {

        @Test
        void conform_card_moves_up_one_level_and_remembers_review_date() {
            CardReview review = complexityCard.review(measure("8"), Waiver.NONE, DAY_1);

            assertThat(review.card().level()).isEqualTo(Level.LEVEL_2);
            assertThat(review.card().lastReviewDate()).contains(DAY_1);
            assertThat(review.previousLevel()).isEqualTo(Level.LEVEL_1);
            assertThat(review.evaluation().conformity()).isEqualTo(Conformity.CONFORM);
            assertThat(review.waived()).isFalse();
        }

        @Test
        void card_with_major_deviation_goes_back_to_level_one() {
            Card levelThreeCard = promoteTimes(complexityCard, 2);

            CardReview review = levelThreeCard.review(measure("13"), Waiver.NONE, DAY_1.plusDays(5));

            assertThat(review.card().level()).isEqualTo(Level.LEVEL_1);
            assertThat(review.previousLevel()).isEqualTo(Level.LEVEL_3);
        }

        @Test
        void card_with_minor_deviation_moves_down_one_level() {
            Card levelThreeCard = promoteTimes(complexityCard, 2);

            CardReview review = levelThreeCard.review(measure("12"), Waiver.NONE, DAY_1.plusDays(5));

            assertThat(review.card().level()).isEqualTo(Level.LEVEL_2);
        }

        @Test
        void waiver_forces_conformity_but_keeps_the_real_evaluation() {
            CardReview review = complexityCard.review(measure("50"), Waiver.FORCE_CONFORMITY, DAY_1);

            assertThat(review.card().level()).isEqualTo(Level.LEVEL_2);
            assertThat(review.evaluation().conformity()).isEqualTo(Conformity.MAJOR_DEVIATION);
            assertThat(review.waived()).isTrue();
        }

        @Test
        void waiver_on_already_conform_measure_is_not_a_derogation() {
            CardReview review = complexityCard.review(measure("5"), Waiver.FORCE_CONFORMITY, DAY_1);

            assertThat(review.waived()).isFalse();
        }

        @Test
        void conform_card_at_level_six_is_stabilized() {
            Card levelSixCard = promoteTimes(complexityCard, 5);

            assertThat(levelSixCard.level()).isEqualTo(Level.LEVEL_6);
            assertThat(levelSixCard.review(measure("1"), Waiver.NONE, DAY_1.plusDays(100)).card().level())
                    .isEqualTo(Level.STABILIZED);
        }

        @Test
        void stabilized_card_cannot_be_reviewed_anymore() {
            Card stabilizedCard = promoteTimes(complexityCard, 6);

            assertThatThrownBy(() -> stabilizedCard.review(measure("1"), Waiver.NONE, DAY_1.plusDays(200)))
                    .isInstanceOf(IllegalStateException.class);
        }

        @Test
        void review_does_not_change_card_identity() {
            assertThat(complexityCard.review(measure("1"), Waiver.NONE, DAY_1).card()).isEqualTo(complexityCard);
        }
    }

    @Nested
    class Schedule {

        @Test
        void never_reviewed_card_is_due_immediately() {
            assertThat(complexityCard.isDueOn(DAY_1)).isTrue();
        }

        @Test
        void card_is_due_once_the_delay_of_its_level_has_elapsed_since_last_review() {
            Card levelTwoCard = complexityCard.review(measure("1"), Waiver.NONE, DAY_1).card();

            assertThat(levelTwoCard.isDueOn(DAY_1.plusDays(1))).isFalse();
            assertThat(levelTwoCard.isDueOn(DAY_1.plusDays(2))).isTrue();
            assertThat(levelTwoCard.isDueOn(DAY_1.plusDays(3))).isTrue();
        }

        @Test
        void level_six_card_waits_thirteen_days_after_entering_the_level() {
            Card levelSixCard = promoteTimes(complexityCard, 5);
            LocalDate enteredLevelSix = levelSixCard.lastReviewDate().orElseThrow();

            assertThat(levelSixCard.isDueOn(enteredLevelSix.plusDays(12))).isFalse();
            assertThat(levelSixCard.isDueOn(enteredLevelSix.plusDays(13))).isTrue();
        }

        @Test
        void stabilized_card_is_never_due() {
            Card stabilizedCard = promoteTimes(complexityCard, 6);

            assertThat(stabilizedCard.isDueOn(DAY_1.plusYears(10))).isFalse();
        }
    }

    private static Card promoteTimes(Card card, int times) {
        Card promoted = card;
        LocalDate reviewDate = DAY_1;
        for (int review = 0; review < times; review++) {
            promoted = promoted.review(measure("1"), Waiver.NONE, reviewDate).card();
            reviewDate = reviewDate.plusDays(13);
        }
        return promoted;
    }

    private static MeasuredValue measure(String value) {
        return MeasuredValue.of(new BigDecimal(value));
    }
}
