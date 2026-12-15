package fr.esgi.cleancode.reviewercode.metric.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MetricTest {
    @ParameterizedTest(name = "{0} is compared {1}")
    @CsvSource({
            "TEST_COVERAGE, AT_LEAST",
            "CYCLOMATIC_COMPLEXITY, AT_MOST",
            "FUNCTION_LENGTH, AT_MOST",
            "PARAMETER_COUNT, AT_MOST",
            "DUPLICATION_RATE, AT_MOST"
    })
    void each_metric_has_its_own_comparison_direction(Metric metric, Comparison expected) {
        assertThat(metric.comparison()).isEqualTo(expected);
    }

    @Test
    void should_expose_label_and_unit() {
        assertThat(Metric.TEST_COVERAGE.label()).isEqualTo("Couverture de test");
        assertThat(Metric.TEST_COVERAGE.unit()).isEqualTo("%");
        assertThat(Metric.FUNCTION_LENGTH.unit()).isEqualTo("lignes");
    }

    @Test
    void should_find_metric_from_its_code() {
        assertThat(Metric.fromCode("DUPLICATION_RATE")).isEqualTo(Metric.DUPLICATION_RATE);
    }

    @Test
    void should_reject_unknown_metric_code() {
        assertThatThrownBy(() -> Metric.fromCode("LINES_OF_CODE"))
                .isInstanceOf(UnknownMetricException.class)
                .hasMessageContaining("LINES_OF_CODE");
    }

    @Test
    void should_reject_missing_metric_code() {
        assertThatThrownBy(() -> Metric.fromCode(null))
                .isInstanceOf(UnknownMetricException.class);
    }
}
