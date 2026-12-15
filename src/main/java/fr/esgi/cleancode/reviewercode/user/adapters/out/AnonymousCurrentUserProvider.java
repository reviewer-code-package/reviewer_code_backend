package fr.esgi.cleancode.reviewercode.user.adapters.out;

import fr.esgi.cleancode.reviewercode.user.domain.CurrentUserProvider;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.springframework.stereotype.Component;

@Component
public class AnonymousCurrentUserProvider implements CurrentUserProvider {

    static final UserId DEFAULT_USER = UserId.of("anonymous");

    @Override
    public UserId currentUser() {
        return DEFAULT_USER;
    }
}
