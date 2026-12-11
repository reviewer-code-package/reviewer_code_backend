package fr.esgi.cleancode.reviewercode.evaluation.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.Comparison;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;

public record Evaluation(
        MeasuredValue measuredValue,
        Threshold threshold,
        Comparison comparison,
        Deviation deviation,
        Conformity conformity) {

    public static Evaluation of(Metric metric, MeasuredValue measure, Threshold threshold) {
        if (metric.isSatisfiedBy(measure, threshold)) {
            return new Evaluation(measure, threshold, metric.comparison(), Deviation.none(), Conformity.CONFORM);
        }
        Deviation deviation = Deviation.between(measure, threshold);
        Conformity conformity = deviation.isMinor() ? Conformity.MINOR_DEVIATION : Conformity.MAJOR_DEVIATION;
        return new Evaluation(measure, threshold, metric.comparison(), deviation, conformity);
    }

    public boolean isConform() {
        return conformity == Conformity.CONFORM;
    }
}
