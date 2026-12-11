package fr.esgi.cleancode.reviewercode.evaluation.adapters.in;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Evaluation;

import java.math.BigDecimal;

import static fr.esgi.cleancode.reviewercode.shared.adapters.in.JsonNumbers.plain;

public record EvaluationResponse(
        BigDecimal measuredValue,
        BigDecimal threshold,
        String comparison,
        BigDecimal deviationRate,
        String conformity) {

    public static EvaluationResponse from(Evaluation evaluation) {
        return new EvaluationResponse(
                plain(evaluation.measuredValue().value()),
                plain(evaluation.threshold().value()),
                evaluation.comparison().name(),
                plain(evaluation.deviation().rate().stripTrailingZeros()),
                evaluation.conformity().name());
    }
}
