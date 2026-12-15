package fr.esgi.cleancode.reviewercode.metric.adapters.in;

import fr.esgi.cleancode.reviewercode.metric.domain.Metric;

public record MetricResponse(String code, String label, String unit, String comparison) {

    public static MetricResponse from(Metric metric) {
        return new MetricResponse(metric.name(), metric.label(), metric.unit(), metric.comparison().name());
    }
}
