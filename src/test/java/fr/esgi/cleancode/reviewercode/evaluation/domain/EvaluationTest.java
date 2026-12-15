package fr.esgi.cleancode.reviewercode.evaluation.domain;

import fr.esgi.cleancode.reviewercode.metric.domain.Comparison;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class EvaluationTest {

    @ParameterizedTest(name = "{0}: measure {1} vs threshold {2} -> {3}")
    @CsvSource({
            "CYCLOMATIC_COMPLEXITY, 10, 10, CONFORM",
            "CYCLOMATIC_COMPLEXITY, 12, 10, MINOR_DEVIATION",
            "CYCLOMATIC_COMPLEXITY, 13, 10, MAJOR_DEVIATION",
            "TEST_COVERAGE, 85, 80, CONFORM",
            "TEST_COVERAGE, 70, 80, MINOR_DEVIATION",
            "TEST_COVERAGE, 50, 80, MAJOR_DEVIATION"
    })
    void conformity_depends_on_metric_direction_and_deviation(
            Metric metric, String measure, String threshold, Conformity expected) {
        Evaluation evaluation = Evaluation.of(metric, measured(measure), threshold(threshold));

        assertThat(evaluation.conformity()).isEqualTo(expected);
    }

    @Test
    void conform_measure_has_no_deviation_even_when_far_above_threshold() {
        Evaluation evaluation = Evaluation.of(Metric.TEST_COVERAGE, measured("100"), threshold("50"));

        assertThat(evaluation.deviation().rate()).isEqualByComparingTo("0");
        assertThat(evaluation.isConform()).isTrue();
    }

    @Test
    void evaluation_exposes_what_was_compared() {
        Evaluation evaluation = Evaluation.of(Metric.CYCLOMATIC_COMPLEXITY, measured("12"), threshold("10"));

        assertThat(evaluation.measuredValue()).isEqualTo(measured("12"));
        assertThat(evaluation.threshold()).isEqualTo(threshold("10"));
        assertThat(evaluation.comparison()).isEqualTo(Comparison.AT_MOST);
        assertThat(evaluation.deviation().rate()).isEqualByComparingTo("0.2");
        assertThat(evaluation.isConform()).isFalse();
    }

    private static MeasuredValue measured(String value) {
        return MeasuredValue.of(new BigDecimal(value));
    }

    private static Threshold threshold(String value) {
        return Threshold.of(new BigDecimal(value));
    }
}
