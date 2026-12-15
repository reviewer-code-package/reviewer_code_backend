package fr.esgi.cleancode.reviewercode.metric.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class ComparisonTest {

    @ParameterizedTest(name = "AT_LEAST: measure {0} vs threshold {1} -> {2}")
    @CsvSource({"80, 80, true", "81, 80, true", "79.9, 80, false"})
    void at_least_is_satisfied_when_measure_is_greater_than_or_equal_to_threshold(
            String measure, String threshold, boolean expected
    ) {
        assertThat(Comparison.AT_LEAST.isSatisfiedBy(measured(measure),threshold(threshold))).isEqualTo(expected);
    }

    @ParameterizedTest(name = "AT_MOST: measure {0} vs threshold {1} -> {2}")
    @CsvSource({"10, 10, true", "9, 10, true", "10.1, 10, false"})
    void at_most_is_satisfied_when_measure_is_lower_than_or_equal_to_threshold(
            String measure, String threshold, boolean expected) {
        assertThat(Comparison.AT_MOST.isSatisfiedBy(measured(measure), threshold(threshold))).isEqualTo(expected);
    }


    private static MeasuredValue measured(String value) {
        return MeasuredValue.of(new BigDecimal(value));
    }

    private static Threshold threshold(String value) {
        return Threshold.of(new BigDecimal(value));
    }
}
