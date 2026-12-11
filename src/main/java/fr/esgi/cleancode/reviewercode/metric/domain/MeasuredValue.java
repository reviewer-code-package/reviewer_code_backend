package fr.esgi.cleancode.reviewercode.metric.domain;

import java.math.BigDecimal;

public record MeasuredValue(BigDecimal value) {
    public MeasuredValue {
        if (value == null || value.signum() < 0) {
            throw new InvalidMeasureException();
        }
        value = value.stripTrailingZeros();
    }
    public static MeasuredValue of(BigDecimal value) {
        return new MeasuredValue(value);
    }
}
