package fr.esgi.cleancode.reviewercode.metric.domain;

public enum Comparison {
    AT_LEAST {
        @Override
        public boolean isSatisfiedBy(MeasuredValue measure, Threshold threshold) {
            return measure.value().compareTo(threshold.value()) >= 0;
        }
    },

    AT_MOST {
        @Override
        public boolean isSatisfiedBy(MeasuredValue measure, Threshold threshold) {
            return measure.value().compareTo(threshold.value()) <= 0;
        }
    };

    public abstract boolean isSatisfiedBy(MeasuredValue measure, Threshold threshold);
}
