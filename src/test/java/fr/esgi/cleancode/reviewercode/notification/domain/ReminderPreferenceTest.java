package fr.esgi.cleancode.reviewercode.notification.domain;

import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

class ReminderPreferenceTest {

    @Test
    void reminder_matches_at_minute_precision() {
        ReminderPreference preference =
                new ReminderPreference(UserId.of("alice"), LocalTime.of(9, 0, 15));

        assertThat(preference.isDueAt(LocalTime.of(9, 0, 59))).isTrue();
        assertThat(preference.isDueAt(LocalTime.of(9, 1))).isFalse();
    }
}