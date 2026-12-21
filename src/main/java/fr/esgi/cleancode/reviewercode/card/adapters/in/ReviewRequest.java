package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;

import java.math.BigDecimal;

public record ReviewRequest(
        BigDecimal measuredValue,
        Boolean forceConformity) {

    public MeasuredValue toMeasuredValue() {
        return MeasuredValue.of(measuredValue);
    }

    public Waiver toWaiver() {
        return Waiver.from(Boolean.TRUE.equals(forceConformity));
    }
}