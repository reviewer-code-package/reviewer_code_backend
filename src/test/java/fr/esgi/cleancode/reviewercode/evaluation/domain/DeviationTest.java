package fr.esgi.cleancode.reviewercode.evaluation.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class DeviationTest {

    @ParameterizedTest(name = "measure {0} vs threshold {1} -> deviation {2}")
    @CsvSource({"12, 10, 0.2", "13, 10, 0.3", "8, 10, 0.2", "60, 80, 0.25", "10, 10, 0"})
    void deviation_is_relative_to_threshold(String measure, String threshold, String expectedRate) {
        Deviation deviation = Deviation.between(measured(measure), threshold(threshold));

        assertThat(deviation.rate()).isEqualByComparingTo(expectedRate);
    }

    @ParameterizedTest(name = "deviation of measure {0} vs 10 is minor: {1}")
    @CsvSource({"12, true", "11.99, true", "12.01, false", "13, false"})
    void deviation_up_to_twenty_percent_is_minor(String measure, boolean expectedMinor) {
        assertThat(Deviation.between(measured(measure), threshold("10")).isMinor()).isEqualTo(expectedMinor);
    }

    @Test
    void no_deviation_has_a_zero_rate() {
        assertThat(Deviation.none().rate()).isEqualByComparingTo("0");
    }

    private static MeasuredValue measured(String value) {
        return MeasuredValue.of(new BigDecimal(value));
    }

    private static Threshold threshold(String value) {
        return Threshold.of(new BigDecimal(value));
    }
}
