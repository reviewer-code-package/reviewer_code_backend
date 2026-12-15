package fr.esgi.cleancode.reviewercode.metric.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class InvalidMeasureException extends DomainValidationException {
    public InvalidMeasureException() {
        super("Measured value must be positive or zero");
    }
}