package fr.esgi.cleancode.reviewercode.reviewsession.application;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.CardRepository;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSession;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionAlreadyStartedException;
import fr.esgi.cleancode.reviewercode.reviewsession.domain.ReviewSessionRepository;
import fr.esgi.cleancode.reviewercode.shared.domain.DateProvider;
import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class StartReviewSession {

    private final CardRepository cardRepository;
    private final ReviewSessionRepository reviewSessionRepository;
    private final CurrentUserProvider currentUserProvider;
    private final DateProvider dateProvider;

    public StartReviewSession(CardRepository cardRepository, ReviewSessionRepository reviewSessionRepository,
                              CurrentUserProvider currentUserProvider, DateProvider dateProvider) {
        this.cardRepository = cardRepository;
        this.reviewSessionRepository = reviewSessionRepository;
        this.currentUserProvider = currentUserProvider;
        this.dateProvider = dateProvider;
    }

    public StartedReviewSession handle(Optional<LocalDate> requestedDate) {
        UserId owner = currentUserProvider.currentUser();
        LocalDate sessionDate = requestedDate.orElseGet(dateProvider::today);
        if (reviewSessionRepository.existsFor(owner, sessionDate)) {
            throw new ReviewSessionAlreadyStartedException(sessionDate);
        }
        List<Card> dueCards = cardRepository.findAllOwnedBy(owner).stream()
                .filter(card -> card.isDueOn(sessionDate))
                .toList();
        reviewSessionRepository.save(ReviewSession.start(owner, sessionDate, dueCards));
        return new StartedReviewSession(sessionDate, dueCards);
    }
}
