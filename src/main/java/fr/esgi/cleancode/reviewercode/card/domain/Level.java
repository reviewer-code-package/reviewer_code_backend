package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Conformity;

public enum Level {

    LEVEL_1(1),
    LEVEL_2(2),
    LEVEL_3(3),
    LEVEL_4(5),
    LEVEL_5(8),
    LEVEL_6(13),
    STABILIZED(0);

    private final int reviewDelayInDays;

    Level(int reviewDelayInDays) {
        this.reviewDelayInDays = reviewDelayInDays;
    }

    public static Level initial() {
        return LEVEL_1;
    }

    public boolean isStabilized() {
        return this == STABILIZED;
    }

    public int reviewDelayInDays() {
        requireInReviewSystem();
        return reviewDelayInDays;
    }

    public Level after(Conformity conformity) {
        requireInReviewSystem();
        return switch (conformity) {
            case CONFORM -> next();
            case MINOR_DEVIATION -> previous();
            case MAJOR_DEVIATION -> initial();
        };
    }

    private Level next() {
        return values()[ordinal() + 1];
    }

    private Level previous() {
        return this == initial() ? initial() : values()[ordinal() - 1];
    }

    private void requireInReviewSystem() {
        if (isStabilized()) {
            throw new IllegalStateException("A stabilized card has left the review system");
        }
    }
}

