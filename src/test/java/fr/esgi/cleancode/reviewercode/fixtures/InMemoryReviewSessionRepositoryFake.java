package fr.esgi.cleancode.reviewercode.fixtures;

import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class InMemoryReviewSessionRepositoryFake implements ReviewSessionRepository {

    private final List<ReviewSession> sessions = new ArrayList<>();

    @Override
    public ReviewSession save(ReviewSession session) {
        sessions.removeIf(existing -> existing.owner().equals(session.owner()) && existing.date().equals(session.date()));
        sessions.add(session);
        return session;
    }

    @Override
    public boolean existsFor(UserId owner, LocalDate date) {
        return sessions.stream().anyMatch(session -> session.owner().equals(owner) && session.date().equals(date));
    }

    @Override
    public Optional<ReviewSession> findLatestOf(UserId owner) {
        return sessions.stream()
                .filter(session -> session.owner().equals(owner))
                .max(Comparator.comparing(ReviewSession::date));
    }
}
