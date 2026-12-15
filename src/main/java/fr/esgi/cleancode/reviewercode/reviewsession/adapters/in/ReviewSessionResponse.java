package fr.esgi.cleancode.reviewercode.reviewsession.adapters.in;

import fr.esgi.cleancode.reviewercode.card.adapters.in.CardResponse;
import fr.esgi.cleancode.reviewercode.reviewsession.application.StartedReviewSession;

import java.util.List;

public record ReviewSessionResponse(String date, List<CardResponse> cards) {

    public static ReviewSessionResponse from(StartedReviewSession session) {
        return new ReviewSessionResponse(
                session.date().toString(),
                session.cards().stream().map(CardResponse::from).toList());
    }
}
