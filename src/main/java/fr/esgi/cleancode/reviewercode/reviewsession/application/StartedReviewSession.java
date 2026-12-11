package fr.esgi.cleancode.reviewercode.reviewsession.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;

import java.time.LocalDate;
import java.util.List;

public record StartedReviewSession(LocalDate date, List<Card> cards) {
}
