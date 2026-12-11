package fr.esgi.cleancode.reviewercode.card.domain;

public record Tag(String label) {

    public Tag {
        if (label == null || label.isBlank()) {
            throw new InvalidTagException();
        }
        label = label.strip();
    }

    public static Tag of(String label) {
        return new Tag(label);
    }
}
