
package fr.esgi.cleancode.reviewercode.notification.application;

import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreference;
import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreferenceRepository;
import fr.esgi.cleancode.reviewercode.notification.domain.ReviewReminderNotifier;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SendReviewRemindersTest {

    private static final UserId ALICE = UserId.of("alice");
    private static final UserId BOB = UserId.of("bob");

    private final List<UserId> notifiedUsers = new ArrayList<>();

    private final ReminderPreferenceRepository preferences = () -> List.of(
            new ReminderPreference(ALICE, LocalTime.of(9, 0)),
            new ReminderPreference(BOB, LocalTime.of(18, 30))
    );

    private final ReviewReminderNotifier notifier = notifiedUsers::add;

    private final SendReviewReminders sendReviewReminders =
            new SendReviewReminders(preferences, notifier);

    @Test
    void notifies_users_whose_reminder_time_has_come() {
        sendReviewReminders.handle(LocalTime.of(9, 0, 42));

        assertThat(notifiedUsers).containsExactly(ALICE);
    }

    @Test
    void notifies_nobody_when_no_reminder_is_scheduled_at_that_minute() {
        sendReviewReminders.handle(LocalTime.of(12, 0));

        assertThat(notifiedUsers).isEmpty();
    }
}
