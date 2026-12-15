package fr.esgi.cleancode.reviewercode.metric.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class UnknownMetricException extends DomainValidationException {
    public UnknownMetricException(String code) {
        super("Unknown metric: " + code);
    }
}
