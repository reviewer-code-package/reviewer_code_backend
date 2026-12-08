package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Conformity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LevelTest {

    @ParameterizedTest(name = "{0} is reviewed every {1} days")
    @CsvSource({"LEVEL_1, 1", "LEVEL_2, 2", "LEVEL_3, 3", "LEVEL_4, 5", "LEVEL_5, 8", "LEVEL_6, 13"})
    void review_delay_follows_fibonacci(Level level, int expectedDays) {
        assertThat(level.reviewDelayInDays()).isEqualTo(expectedDays);
    }

    @Test
    void stabilized_level_has_no_review_delay() {
        assertThatThrownBy(Level.STABILIZED::reviewDelayInDays).isInstanceOf(IllegalStateException.class);
    }

    @ParameterizedTest(name = "{0} after {1} -> {2}")
    @CsvSource({
            "LEVEL_1, CONFORM, LEVEL_2",
            "LEVEL_5, CONFORM, LEVEL_6",
            "LEVEL_6, CONFORM, STABILIZED",
            "LEVEL_3, MINOR_DEVIATION, LEVEL_2",
            "LEVEL_2, MINOR_DEVIATION, LEVEL_1",
            "LEVEL_1, MINOR_DEVIATION, LEVEL_1",
            "LEVEL_6, MAJOR_DEVIATION, LEVEL_1",
            "LEVEL_2, MAJOR_DEVIATION, LEVEL_1",
            "LEVEL_1, MAJOR_DEVIATION, LEVEL_1"
    })
    void level_moves_according_to_conformity(Level level, Conformity conformity, Level expected) {
        assertThat(level.after(conformity)).isEqualTo(expected);
    }

    @Test
    void stabilized_level_cannot_be_reviewed() {
        assertThatThrownBy(() -> Level.STABILIZED.after(Conformity.CONFORM)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void only_stabilized_level_has_left_the_review_system() {
        assertThat(Level.STABILIZED.isStabilized()).isTrue();
        assertThat(Level.LEVEL_6.isStabilized()).isFalse();
    }
}
