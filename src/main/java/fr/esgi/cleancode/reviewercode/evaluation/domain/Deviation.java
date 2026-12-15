package fr.esgi.cleancode.reviewercode.evaluation.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;

import java.math.BigDecimal;
import java.math.MathContext;

public record Deviation(BigDecimal rate) {

    public static final BigDecimal MINOR_DEVIATION_TOLERANCE = new BigDecimal("0.20");

    public static Deviation none() {
        return new Deviation(BigDecimal.ZERO);
    }

    public static Deviation between(MeasuredValue measure, Threshold threshold) {
        BigDecimal gap = measure.value().subtract(threshold.value()).abs();
        return new Deviation(gap.divide(threshold.value(), MathContext.DECIMAL64));
    }

    public boolean isMinor() {
        return rate.compareTo(MINOR_DEVIATION_TOLERANCE) <= 0;
    }
}
