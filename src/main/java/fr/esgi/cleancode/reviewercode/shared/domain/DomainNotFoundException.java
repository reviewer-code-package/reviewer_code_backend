package fr.esgi.cleancode.reviewercode.shared.domain;

public abstract class DomainNotFoundException extends DomainException {
    protected DomainNotFoundException(String message) {
        super(message);
    }
}
