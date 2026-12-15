package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.application.CreateCardCommand;

import java.math.BigDecimal;
import java.util.List;

public record CardRequest(String module, String metric, BigDecimal threshold, List<String> tags) {

    public CreateCardCommand toCommand() {
        return new CreateCardCommand(module, metric, threshold, tags);
    }
}
