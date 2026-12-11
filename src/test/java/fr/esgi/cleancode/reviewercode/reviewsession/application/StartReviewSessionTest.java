package fr.esgi.cleancode.reviewercode.reviewsession.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.fixtures.FixedDateProvider;
import fr.esgi.cleancode.reviewercode.fixtures.InMemoryReviewSessionRepositoryFake;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionAlreadyStartedException;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StartReviewSessionTest {

    private static final UserId ALICE = UserId.of("alice");
    private static final LocalDate TODAY = LocalDate.of(2026, 3, 10);

    private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
    private final InMemoryReviewSessionRepositoryFake sessionRepository = new InMemoryReviewSessionRepositoryFake();
    private final FixedDateProvider dateProvider = new FixedDateProvider(TODAY);
    private final StartReviewSession startReviewSession = new StartReviewSession(
            cardRepository, sessionRepository, new FixedCurrentUser(ALICE), dateProvider);

    @Test
    void session_proposes_due_cards_of_current_user_at_today_date_by_default() {
        Card newCard = cardRepository.save(card(ALICE));
        cardRepository.save(card(UserId.of("bob")));

        StartedReviewSession session = startReviewSession.handle(Optional.empty());

        assertThat(session.date()).isEqualTo(TODAY);
        assertThat(session.cards()).containsExactly(newCard);
        assertThat(sessionRepository.existsFor(ALICE, TODAY)).isTrue();
    }

    @Test
    void session_can_be_started_for_a_given_date() {
        LocalDate requestedDate = TODAY.plusDays(4);

        assertThat(startReviewSession.handle(Optional.of(requestedDate)).date()).isEqualTo(requestedDate);
    }

    @Test
    void session_does_not_propose_cards_whose_delay_has_not_elapsed() {
        Card reviewedYesterdayToLevelTwo = card(ALICE).review(conformMeasure(), Waiver.NONE, TODAY.minusDays(1)).card();
        cardRepository.save(reviewedYesterdayToLevelTwo);

        assertThat(startReviewSession.handle(Optional.empty()).cards()).isEmpty();
    }

    @Test
    void only_one_session_per_day_is_allowed() {
        startReviewSession.handle(Optional.empty());

        assertThatThrownBy(() -> startReviewSession.handle(Optional.empty()))
                .isInstanceOf(ReviewSessionAlreadyStartedException.class);
    }

    @Test
    void cards_not_reviewed_during_a_session_are_proposed_again_in_the_next_one() {
        Card forgottenCard = cardRepository.save(card(ALICE));
        startReviewSession.handle(Optional.empty());

        dateProvider.moveTo(TODAY.plusDays(1));

        assertThat(startReviewSession.handle(Optional.empty()).cards()).containsExactly(forgottenCard);
    }

    private static MeasuredValue conformMeasure() {
        return MeasuredValue.of(new BigDecimal("90"));
    }

    private static Card card(UserId owner) {
        return Card.create(owner, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(new BigDecimal("80")), Set.of());
    }
}
