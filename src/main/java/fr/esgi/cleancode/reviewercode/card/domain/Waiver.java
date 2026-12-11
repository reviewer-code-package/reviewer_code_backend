package fr.esgi.cleancode.reviewercode.card.domain;

public enum Waiver {
    NONE,
    FORCE_CONFORMITY;

    public static Waiver from(boolean forceConformity) {
        return forceConformity ? FORCE_CONFORMITY : NONE;
    }
}
