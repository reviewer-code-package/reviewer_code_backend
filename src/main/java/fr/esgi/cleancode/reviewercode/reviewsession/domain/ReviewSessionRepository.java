package fr.esgi.cleancode.reviewercode.reviewsession.domain;

import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalDate;
import java.util.Optional;

public interface ReviewSessionRepository {

    ReviewSession save(ReviewSession session);

    boolean existsFor(UserId owner, LocalDate date);

    Optional<ReviewSession> findLatestOf(UserId owner);
}
