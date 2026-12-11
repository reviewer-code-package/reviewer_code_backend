package fr.esgi.cleancode.reviewercode.card.application;

import java.math.BigDecimal;
import java.util.List;

public record CreateCardCommand(String module, String metric, BigDecimal threshold, List<String> tags) {

    public CreateCardCommand {
        tags = tags == null ? List.of() : List.copyOf(tags);
    }
}
