package fr.esgi.cleancode.reviewercode.card.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CardIdTest {

    @Test
    void should_generate_distinct_ids() {
        assertThat(CardId.generate()).isNotEqualTo(CardId.generate());
    }

    @Test
    void should_parse_uuid_string() {
        String uuid = "3fa85f64-5717-4562-b3fc-2c963f66afa6";

        assertThat(CardId.parse(uuid).value()).hasToString(uuid);
    }

    @Test
    void should_reject_malformed_id() {
        assertThatThrownBy(() -> CardId.parse("not-a-uuid")).isInstanceOf(CardNotFoundException.class);
    }
}