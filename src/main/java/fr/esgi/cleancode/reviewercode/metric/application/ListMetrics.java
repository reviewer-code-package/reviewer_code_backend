package fr.esgi.cleancode.reviewercode.metric.application;


import fr.esgi.cleancode.reviewercode.metric.domain.Metric;

import java.util.List;

public class ListMetrics {

    public List<Metric> handle() {
        return List.of(Metric.values());
    }
}
