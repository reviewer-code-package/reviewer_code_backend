package fr.esgi.cleancode.reviewercode.metric.domain;

import java.util.Arrays;

public enum Metric {
    TEST_COVERAGE("Couverture de test", "%", Comparison.AT_LEAST),
    CYCLOMATIC_COMPLEXITY("Complexité cyclomatique maximale", "", Comparison.AT_MOST),
    FUNCTION_LENGTH("Longueur maximale d'une fonction", "lignes", Comparison.AT_MOST),
    PARAMETER_COUNT("Nombre maximal de paramètres d'une fonction", "", Comparison.AT_MOST),
    DUPLICATION_RATE("Taux de duplication", "%", Comparison.AT_MOST);

    private final String label;
    private final String unit;
    private final Comparison comparison;

    Metric(String label, String unit, Comparison comparison) {
        this.label = label;
        this.unit = unit;
        this.comparison = comparison;
    }

    public static Metric fromCode(String code) {
        return Arrays.stream(values())
                .filter(metric -> metric.name().equals(code))
                .findFirst()
                .orElseThrow(() -> new UnknownMetricException(code));
    }

    public boolean isSatisfiedBy(MeasuredValue measure, Threshold threshold) {
        return comparison.isSatisfiedBy(measure, threshold);
    }

    public String label() {
        return label;
    }

    public String unit() {
        return unit;
    }

    public Comparison comparison() {
        return comparison;
    }
}
