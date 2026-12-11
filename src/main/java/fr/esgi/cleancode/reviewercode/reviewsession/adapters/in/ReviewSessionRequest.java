package fr.esgi.cleancode.reviewercode.reviewsession.adapters.in;

import java.time.LocalDate;
import java.util.Optional;

public record ReviewSessionRequest(LocalDate date) {

    public static Optional<LocalDate> dateOf(ReviewSessionRequest request) {
        return Optional.ofNullable(request).map(ReviewSessionRequest::date);
    }
}
