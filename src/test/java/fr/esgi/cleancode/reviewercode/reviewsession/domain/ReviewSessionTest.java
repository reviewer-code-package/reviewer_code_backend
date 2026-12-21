package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviewSessionTest {

    private static final UserId ALICE = UserId.of("alice");
    private static final LocalDate TODAY = LocalDate.of(2026, 3, 10);

    private final Card proposedCard = card();
    private final ReviewSession session = ReviewSession.start(ALICE, TODAY, List.of(proposedCard));

    @Test
    void session_proposes_the_cards_it_was_started_with() {
        assertThat(session.owner()).isEqualTo(ALICE);
        assertThat(session.date()).isEqualTo(TODAY);
        assertThat(session.proposedCards()).containsExactly(proposedCard.id());
    }

    @Test
    void recording_a_review_marks_the_card_as_reviewed() {
        ReviewSession afterReview = session.recordReviewOf(proposedCard.id());

        assertThat(afterReview.hasReviewed(proposedCard.id())).isTrue();
        assertThat(session.hasReviewed(proposedCard.id())).isFalse();
    }

    @Test
    void card_not_proposed_in_the_session_cannot_be_reviewed() {
        CardId otherCard = card().id();

        assertThatThrownBy(() -> session.recordReviewOf(otherCard))
                .isInstanceOf(CardNotProposedException.class);
    }

    @Test
    void card_cannot_be_reviewed_twice_in_the_same_session() {
        ReviewSession afterReview = session.recordReviewOf(proposedCard.id());

        assertThatThrownBy(() -> afterReview.recordReviewOf(proposedCard.id()))
                .isInstanceOf(CardAlreadyReviewedException.class);
    }

    private static Card card() {
        return Card.create(ALICE, ModulePath.of("a"), Metric.TEST_COVERAGE, Threshold.of(BigDecimal.ONE), Set.of());
    }
}
