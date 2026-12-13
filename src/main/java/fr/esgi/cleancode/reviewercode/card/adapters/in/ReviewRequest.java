package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.domain.Waiver;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;

import java.math.BigDecimal;

public record ReviewRequest(
        BigDecimal measuredValue,
        boolean forceConformity) {

    public MeasuredValue toMeasuredValue() {
        return MeasuredValue.of(measuredValue);
    }

    public Waiver toWaiver() {
        return Waiver.from(forceConformity);
    }
}