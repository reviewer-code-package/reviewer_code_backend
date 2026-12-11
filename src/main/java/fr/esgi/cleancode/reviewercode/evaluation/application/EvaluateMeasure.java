package fr.esgi.cleancode.reviewercode.evaluation.application;

import fr.esgi.cleancode.reviewercode.card.application.CurrentUserCards;
import fr.esgi.cleancode.reviewercode.evaluation.domain.Evaluation;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;

import java.math.BigDecimal;

public class EvaluateMeasure {

    private final CurrentUserCards currentUserCards;

    public EvaluateMeasure(CurrentUserCards currentUserCards) {
        this.currentUserCards = currentUserCards;
    }

    public Evaluation handle(String cardId, BigDecimal measuredValue) {
        MeasuredValue measure = MeasuredValue.of(measuredValue);
        return currentUserCards.get(cardId).evaluate(measure);
    }
}
