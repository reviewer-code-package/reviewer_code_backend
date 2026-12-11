package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Evaluation;

public record CardReview(Card card, Evaluation evaluation, Level previousLevel, boolean waived) {
}
