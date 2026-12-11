package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainConflictException;

import java.time.LocalDate;

public class ReviewSessionAlreadyStartedException extends DomainConflictException {

    public ReviewSessionAlreadyStartedException(LocalDate date) {
        super("A review session has already been done on " + date);
    }
}
