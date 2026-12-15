package fr.esgi.cleancode.reviewercode.metric.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class InvalidThresholdException extends DomainValidationException {
    public InvalidThresholdException() {
        super("Threshold must be strictly positive");
    }
}
