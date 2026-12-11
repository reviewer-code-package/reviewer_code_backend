package fr.esgi.cleancode.reviewercode.user.domain;

public record UserId(String value) {

    public UserId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("User id must not be blank");
        }
    }

    public static UserId of(String value) {
        return new UserId(value);
    }
}
