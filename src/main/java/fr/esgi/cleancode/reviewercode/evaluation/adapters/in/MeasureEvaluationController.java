package fr.esgi.cleancode.reviewercode.evaluation.adapters.in;

import fr.esgi.cleancode.reviewercode.evaluation.application.EvaluateMeasure;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeasureEvaluationController {

    private final EvaluateMeasure evaluateMeasure;

    public MeasureEvaluationController(EvaluateMeasure evaluateMeasure) {
        this.evaluateMeasure = evaluateMeasure;
    }

    @PostMapping("/cards/{cardId}/evaluation")
    public EvaluationResponse evaluateMeasure(@PathVariable String cardId, @RequestBody MeasureRequest request) {
        return EvaluationResponse.from(evaluateMeasure.handle(cardId, request.measuredValue()));
    }
}
