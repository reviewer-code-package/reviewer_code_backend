package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class InvalidModulePathException extends DomainValidationException {
    public InvalidModulePathException() {
        super("Module path must not be blank");
    }
}
