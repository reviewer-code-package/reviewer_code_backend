package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;

public class InvalidTagException extends DomainValidationException {

    public InvalidTagException() {
        super("Tag must not be blank");
    }
}
