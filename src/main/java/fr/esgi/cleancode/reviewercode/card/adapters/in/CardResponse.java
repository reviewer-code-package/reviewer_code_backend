package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.domain.Card;
import fr.esgi.cleancode.reviewercode.card.domain.Tag;
import fr.esgi.cleancode.reviewercode.shared.adapters.in.JsonNumbers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CardResponse(
        String id,
        String module,
        String metric,
        BigDecimal threshold,
        List<String> tags,
        String level,
        String lastReviewDate) {

    public static CardResponse from(Card card) {
        return new CardResponse(
                card.id().toString(),
                card.module().value(),
                card.metric().name(),
                JsonNumbers.plain(card.threshold().value()),
                card.tags().stream().map(Tag::label).toList(),
                card.level().name(),
                card.lastReviewDate().map(LocalDate::toString).orElse(null));
    }
}
