package fr.esgi.cleancode.reviewercode.metric.domain;

import java.math.BigDecimal;

public record Threshold(BigDecimal value) {
    public Threshold {
        if (value == null || value.signum() <= 0) {
            throw new InvalidThresholdException();
        }
        value = value.stripTrailingZeros();
    }

    public static Threshold of(BigDecimal value) {
        return new Threshold(value);
    }
}
