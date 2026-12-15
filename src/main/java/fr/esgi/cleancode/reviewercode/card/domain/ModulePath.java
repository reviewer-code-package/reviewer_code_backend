package fr.esgi.cleancode.reviewercode.card.domain;

public record ModulePath(String value) {

    public ModulePath {
        if (value == null || value.isBlank()) {
            throw new InvalidModulePathException();
        }
        value = value.strip();
    }

    public static ModulePath of(String value) {
        return new ModulePath(value);
    }
}
