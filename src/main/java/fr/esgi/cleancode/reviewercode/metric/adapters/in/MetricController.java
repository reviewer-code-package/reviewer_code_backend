package fr.esgi.cleancode.reviewercode.metric.adapters.in;


import fr.esgi.cleancode.reviewercode.metric.application.ListMetrics;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/metrics")
public class MetricController {

    private final ListMetrics listMetrics;

    public MetricController(ListMetrics listMetrics) {
        this.listMetrics = listMetrics;
    }

    @GetMapping
    public List<MetricResponse> getMetrics() {
        return listMetrics.handle().stream()
                .map(MetricResponse::from)
                .toList();
    }
}
