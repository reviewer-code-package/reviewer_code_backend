package fr.esgi.cleancode.reviewercode.card.domain;

import java.util.UUID;

public record CardId(UUID value) {

    public static CardId generate() {
        return new CardId(UUID.randomUUID());
    }

    public static CardId parse(String value) {
        try {
            return new CardId(UUID.fromString(value));
        } catch (IllegalArgumentException malformedId) {
            throw new CardNotFoundException(value);
        }
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
