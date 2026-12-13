
package fr.esgi.cleancode.reviewercode.card.application;

import fr.esgi.cleancode.reviewercode.card.adapters.out.InMemoryCardRepositoryFake;
import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardReview;
import fr.esgi.cleancode.reviewercode.card.domain.ModulePath;
import fr.esgi.cleancode.reviewercode.card.domain.Level;
import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.fixtures.FixedDateProvider;
import fr.esgi.cleancode.reviewercode.fixtures.InMemoryReviewSessionRepositoryFake;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSession;
import fr.esgi.cleancode.reviewercode.user.adapters.in.FixedCurrentUser;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ReviewCardTest {

	private static final UserId ALICE = UserId.of("alice");
	private static final LocalDate TODAY = LocalDate.of(2026, 3, 10);

	private final InMemoryCardRepositoryFake cardRepository = new InMemoryCardRepositoryFake();
	private final InMemoryReviewSessionRepositoryFake sessionRepository =
			new InMemoryReviewSessionRepositoryFake();
	private final FixedDateProvider dateProvider = new FixedDateProvider(TODAY);

	private final ReviewCard reviewCard = new ReviewCard(
			cardRepository,
			sessionRepository,
			new FixedCurrentUser(ALICE),
			dateProvider
			);

	@Test
	void should_record_a_conform_review_and_move_card_to_next_level() {
		Card card = cardRepository.save(Card.create(
				ALICE,
				ModulePath.of("src/main/java/fr/esgi/cleancode/reviewercode/card/domain/Card.java"),
				Metric.TEST_COVERAGE,
				Threshold.of(new BigDecimal("80")),
				Set.of()
				));
		sessionRepository.save(ReviewSession.start(ALICE, TODAY, List.of(card)));

		reviewCard.handle(card.id(), MeasuredValue.of(new BigDecimal("90")), Waiver.NONE);

		assertThat(cardRepository.findById(card.id()))
		.get()
		.extracting(Card::level)
		.isEqualTo(Level.LEVEL_2);

		assertThat(sessionRepository.findLatestOf(ALICE))
		.get()
		.extracting(session -> session.hasReviewed(card.id()))
		.isEqualTo(true);
	}


	@Test
	void should_force_conformity_and_move_card_to_next_level_when_waiver_is_enabled() {
		Card card = cardRepository.save(Card.create(
				ALICE,
				ModulePath.of("src/main/java/fr/esgi/cleancode/reviewercode/card/domain/Card.java"),
				Metric.TEST_COVERAGE,
				Threshold.of(new BigDecimal("80")),
				Set.of()
				));
		sessionRepository.save(ReviewSession.start(ALICE, TODAY, List.of(card)));

		CardReview review = reviewCard.handle(
				card.id(),
				MeasuredValue.of(new BigDecimal("60")),
				Waiver.FORCE_CONFORMITY
				);

		assertThat(review.waived()).isTrue();
		assertThat(cardRepository.findById(card.id()))
		.get()
		.extracting(Card::level)
		.isEqualTo(Level.LEVEL_2);
	}

}
