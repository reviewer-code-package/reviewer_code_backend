package fr.esgi.cleancode.reviewercode.card.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ModulePathTest {

    @Test
    void should_keep_trimmed_path() {
        assertThat(ModulePath.of("  src/order/OrderService.ts ").value()).isEqualTo("src/order/OrderService.ts");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void should_reject_blank_path(String path) {
        assertThatThrownBy(() -> ModulePath.of(path)).isInstanceOf(InvalidModulePathException.class);
    }
}