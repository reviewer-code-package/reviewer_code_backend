package fr.esgi.cleancode.reviewercode.metric.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MeasuredValueTest {
    @Test
    void should_accept_zero_measure() {
        assertThat(MeasuredValue.of(BigDecimal.ZERO).value()).isEqualByComparingTo("0");
    }

    @Test
    void should_reject_negative_measure() {
        assertThatThrownBy(() -> MeasuredValue.of(new BigDecimal("-1")))
                .isInstanceOf(InvalidMeasureException.class);
    }

    @Test
    void should_reject_missing_measure() {
        assertThatThrownBy(() -> MeasuredValue.of(null))
                .isInstanceOf(InvalidMeasureException.class);
    }

    @Test
    void should_be_equal_when_values_are_numerically_equal() {
        assertThat(MeasuredValue.of(new BigDecimal("12.00"))).isEqualTo(MeasuredValue.of(new BigDecimal("12")));
    }
}
