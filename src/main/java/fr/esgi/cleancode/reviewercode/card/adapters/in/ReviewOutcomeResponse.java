package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.domain.CardReview;
import fr.esgi.cleancode.reviewercode.evaluation.adapters.in.EvaluationResponse;

public record ReviewOutcomeResponse(
        CardResponse card,
        EvaluationResponse evaluation,
        String previousLevel,
        boolean waived) {

    public static ReviewOutcomeResponse from(CardReview review) {
        return new ReviewOutcomeResponse(
                CardResponse.from(review.card()),
                EvaluationResponse.from(review.evaluation()),
                review.previousLevel().name(),
                review.waived());
    }
}