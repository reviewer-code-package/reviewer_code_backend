package fr.esgi.cleancode.reviewercode.user.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserIdTest {

    @Test
    void should_be_equal_by_value() {
        assertThat(UserId.of("alice")).isEqualTo(UserId.of("alice"));
    }

    @Test
    void should_reject_blank_value() {
        assertThatThrownBy(() -> UserId.of(" ")).isInstanceOf(IllegalArgumentException.class);
    }
}
