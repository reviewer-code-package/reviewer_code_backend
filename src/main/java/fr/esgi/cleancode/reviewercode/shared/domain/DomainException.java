package fr.esgi.cleancode.reviewercode.shared.domain;

public abstract class DomainException extends RuntimeException {
    protected DomainException(String message) {
        super(message);
    }
}
