package fr.esgi.cleancode.reviewercode.metric.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ThresholdTest {
    @Test
    void should_create_threshold_when_value_is_strictly_positive() {
        Threshold threshold = Threshold.of(new BigDecimal("10"));

        assertThat(threshold.value()).isEqualByComparingTo("10");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-0.5"})
    void should_reject_threshold_when_value_is_not_strictly_positive(String value) {
        assertThatThrownBy(() -> Threshold.of(new BigDecimal(value)))
                .isInstanceOf(InvalidThresholdException.class);
    }

    @Test
    void should_reject_missing_threshold() {
        assertThatThrownBy(() -> Threshold.of(null))
                .isInstanceOf(InvalidThresholdException.class);
    }

    @Test
    void should_be_equal_when_values_are_numerically_equal() {
        assertThat(Threshold.of(new BigDecimal("10.0"))).isEqualTo(Threshold.of(new BigDecimal("10")));
    }
}
