package fr.esgi.cleancode.reviewercode.shared.domain;

public abstract class DomainConflictException extends DomainException {
    protected DomainConflictException(String message) {
        super(message);
    }
}

