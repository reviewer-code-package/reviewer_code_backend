package fr.esgi.cleancode.reviewercode.shared.adapters.in;

import java.math.BigDecimal;

public final class JsonNumbers {

    private JsonNumbers() {
    }

    public static BigDecimal plain(BigDecimal value) {
        return new BigDecimal(value.toPlainString());
    }
}
