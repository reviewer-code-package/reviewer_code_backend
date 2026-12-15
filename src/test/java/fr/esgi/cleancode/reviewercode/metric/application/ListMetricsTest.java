package fr.esgi.cleancode.reviewercode.metric.application;

import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ListMetricsTest {
    @Test
    void should_list_every_available_metric() {
        ListMetrics listMetrics = new ListMetrics();

        assertThat(listMetrics.handle()).containsExactly(Metric.values());
    }
}
