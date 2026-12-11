package fr.esgi.cleancode.reviewercode.card.domain;

import java.util.Collections;
import java.util.Set;

public final class TagFilter {

    private final Set<Tag> acceptedTags;

    private TagFilter(Set<Tag> acceptedTags) {
        this.acceptedTags = Set.copyOf(acceptedTags);
    }

    public static TagFilter none() {
        return new TagFilter(Set.of());
    }

    public static TagFilter anyOf(Set<Tag> tags) {
        return new TagFilter(tags);
    }

    public boolean matches(Card card) {
        return acceptedTags.isEmpty() || !Collections.disjoint(acceptedTags, card.tags());
    }
}
