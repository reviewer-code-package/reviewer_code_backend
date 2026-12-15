package fr.esgi.cleancode.reviewercode.user.adapters.in;

import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

public record FixedCurrentUser(UserId userId) implements CurrentUserProvider {

    @Override
    public UserId currentUser() {
        return userId;
    }
}
