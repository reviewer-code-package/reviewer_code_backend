package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.CardNotFoundException;
import fr.esgi.cleancode.reviewercode.card.domain.CardReview;
import fr.esgi.cleancode.reviewercode.card.domain.Level;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.fixtures.FixedDateProvider;
import fr.esgi.cleancode.reviewercode.fixtures.InMemoryReviewSessionRepositoryFake;
import fr.esgi.cleancode.reviewercode.metric.domain.InvalidMeasureException;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.reviewsession.application.StartReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.CardAlreadyReviewedException;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.CardNotProposedException;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviewCardTest {

    private static final UserId ALICE = UserId.of("alice");
    private static final LocalDate SESSION_DATE = LocalDate.of(2026, 3, 10);

    private final CurrentUserProvider currentUser = new FixedCurrentUser(ALICE);
    private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
    private final InMemoryReviewSessionRepositoryFake sessionRepository = new InMemoryReviewSessionRepositoryFake();
    private final StartReviewSession startReviewSession = new StartReviewSession(
            cardRepository, sessionRepository, currentUser, new FixedDateProvider(SESSION_DATE));
    private final ReviewCard reviewCard = new ReviewCard(cardRepository, sessionRepository, currentUser);

    private final Card complexityCard = cardRepository.save(complexityCard("a"));

    @Test
    void conform_card_moves_up_and_is_saved_with_session_date_as_last_review() {
        startReviewSession.handle();

        CardReview review = review(complexityCard.id(), "8", Waiver.NONE);

        assertThat(review.previousLevel()).isEqualTo(Level.LEVEL_1);
        Card savedCard = cardRepository.findById(complexityCard.id()).orElseThrow();
        assertThat(savedCard.level()).isEqualTo(Level.LEVEL_2);
        assertThat(savedCard.lastReviewDate()).contains(SESSION_DATE);
        assertThat(sessionRepository.findLatestOf(ALICE).orElseThrow().hasReviewed(complexityCard.id())).isTrue();
    }

    @Test
    void review_uses_the_date_of_the_latest_session() {
        LocalDate requestedDate = SESSION_DATE.plusDays(7);
        startReviewSession.handle(requestedDate);

        assertThat(review(complexityCard.id(), "8", Waiver.NONE).card().lastReviewDate()).contains(requestedDate);
    }

    @Test
    void forced_conformity_is_reported_as_waived() {
        startReviewSession.handle();

        CardReview review = review(complexityCard.id(), "30", Waiver.from(true));

        assertThat(review.waived()).isTrue();
        assertThat(review.card().level()).isEqualTo(Level.LEVEL_2);
    }

    @Test
    void card_cannot_be_reviewed_without_a_session() {
        assertThatThrownBy(() -> review(complexityCard.id(), "8", Waiver.NONE))
                .isInstanceOf(CardNotProposedException.class);
    }

    @Test
    void card_created_after_the_session_started_cannot_be_reviewed() {
        startReviewSession.handle();
        Card lateCard = cardRepository.save(complexityCard("b"));

        assertThatThrownBy(() -> review(lateCard.id(), "1", Waiver.NONE))
                .isInstanceOf(CardNotProposedException.class);
    }

    @Test
    void card_cannot_be_reviewed_twice_in_a_session() {
        startReviewSession.handle();
        review(complexityCard.id(), "8", Waiver.NONE);

        assertThatThrownBy(() -> review(complexityCard.id(), "8", Waiver.NONE))
                .isInstanceOf(CardAlreadyReviewedException.class);
    }

    @Test
    void invalid_measure_leaves_the_card_reviewable() {
        startReviewSession.handle();

        assertThatThrownBy(() -> review(complexityCard.id(), "-1", Waiver.NONE))
                .isInstanceOf(InvalidMeasureException.class);
        assertThat(review(complexityCard.id(), "8", Waiver.NONE).card().level()).isEqualTo(Level.LEVEL_2);
    }

    @Test
    void unknown_card_is_not_found() {
        CardId unknownCard = CardId.parse(UUID.randomUUID().toString());

        assertThatThrownBy(() -> review(unknownCard, "1", Waiver.NONE))
                .isInstanceOf(CardNotFoundException.class);
    }

    private CardReview review(CardId cardId, String measure, Waiver waiver) {
        return reviewCard.handle(cardId, MeasuredValue.of(new BigDecimal(measure)), waiver);
    }

    private static Card complexityCard(String module) {
        return Card.create(ALICE, ModulePath.of(module),
                Metric.CYCLOMATIC_COMPLEXITY, Threshold.of(BigDecimal.TEN), Set.of());
    }
}
