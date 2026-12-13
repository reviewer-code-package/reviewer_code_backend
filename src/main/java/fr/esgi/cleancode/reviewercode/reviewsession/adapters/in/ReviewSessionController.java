package fr.esgi.cleancode.reviewercode.reviewsession.adapters.in;

import fr.esgi.cleancode.reviewercode.reviewsession.application.StartReviewSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/review-sessions")
public class ReviewSessionController {

    private final StartReviewSession startReviewSession;

    public ReviewSessionController(StartReviewSession startReviewSession) {
        this.startReviewSession = startReviewSession;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewSessionResponse startReviewSession(@RequestBody(required = false) ReviewSessionRequest request) {
        return ReviewSessionResponse.from(ReviewSessionRequest.dateOf(request)
                .map(startReviewSession::handle)
                .orElseGet(startReviewSession::handle)
);
}
}