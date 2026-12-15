package fr.esgi.cleancode.reviewercode.notification.domain;

import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Time of the day at which a developer wants to be reminded to start the review session.
 */
public record ReminderPreference(UserId user, LocalTime reminderTime) {

    public ReminderPreference {
        Objects.requireNonNull(user);
        reminderTime = reminderTime.truncatedTo(ChronoUnit.MINUTES);
    }

    public boolean isDueAt(LocalTime time) {
        return reminderTime.equals(time.truncatedTo(ChronoUnit.MINUTES));
    }
}