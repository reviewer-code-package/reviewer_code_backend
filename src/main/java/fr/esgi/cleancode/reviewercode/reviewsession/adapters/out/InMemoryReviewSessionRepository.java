package fr.esgi.cleancode.reviewercode.reviewsession.adapters.out;

import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryReviewSessionRepository implements ReviewSessionRepository {

    private record SessionKey(UserId owner, LocalDate date) {
    }

    private final Map<SessionKey, ReviewSession> sessions = new ConcurrentHashMap<>();

    @Override
    public ReviewSession save(ReviewSession session) {
        sessions.put(new SessionKey(session.owner(), session.date()), session);
        return session;
    }

    @Override
    public boolean existsFor(UserId owner, LocalDate date) {
        return sessions.containsKey(new SessionKey(owner, date));
    }

    @Override
    public Optional<ReviewSession> findLatestOf(UserId owner) {
        return sessions.values().stream()
                .filter(session -> session.owner().equals(owner))
                .max(Comparator.comparing(ReviewSession::date));
    }
}
