package fr.esgi.cleancode.reviewercode.shared.domain;

public abstract class DomainValidationException extends DomainException {
    protected DomainValidationException(String message) {
        super(message);
    }
}
