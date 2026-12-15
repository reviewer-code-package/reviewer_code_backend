package fr.esgi.cleancode.reviewercode.card.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TagTest {

    @Test
    void should_keep_trimmed_label() {
        assertThat(Tag.of(" domain ").label()).isEqualTo("domain");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    void should_reject_blank_label(String label) {
        assertThatThrownBy(() -> Tag.of(label)).isInstanceOf(InvalidTagException.class);
    }
}
