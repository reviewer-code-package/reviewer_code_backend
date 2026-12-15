package fr.esgi.cleancode.reviewercode.shared.adapters.out;

import fr.esgi.cleancode.reviewercode.shared.domain.DateProvider;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.LocalDate;

@Component
public class SystemDateProvider implements DateProvider {

    private final Clock clock;

    public SystemDateProvider(Clock clock) {
        this.clock = clock;
    }

    @Override
    public LocalDate today() {
        return LocalDate.now(clock);
    }
}
