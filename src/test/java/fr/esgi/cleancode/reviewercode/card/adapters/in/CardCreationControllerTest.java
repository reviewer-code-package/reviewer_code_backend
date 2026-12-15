package fr.esgi.cleancode.reviewercode.card.adapters.in;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CardCreationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_create_card_at_level_one() throws Exception {
        mockMvc.perform(post("/cards").contentType(MediaType.APPLICATION_JSON).content("""
                        {"module": "src/order/OrderService.ts", "metric": "CYCLOMATIC_COMPLEXITY",
                         "threshold": 10, "tags": ["back", "domain"]}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(notNullValue()))
                .andExpect(jsonPath("$.module").value("src/order/OrderService.ts"))
                .andExpect(jsonPath("$.metric").value("CYCLOMATIC_COMPLEXITY"))
                .andExpect(jsonPath("$.threshold").value(10))
                .andExpect(jsonPath("$.tags", containsInAnyOrder("back", "domain")))
                .andExpect(jsonPath("$.level").value("LEVEL_1"))
                .andExpect(jsonPath("$.lastReviewDate").value(nullValue()));
    }

    @Test
    void should_reject_blank_module() throws Exception {
        expectBadRequest("""
                {"module": "", "metric": "TEST_COVERAGE", "threshold": 80}
                """);
    }

    @Test
    void should_reject_unknown_metric() throws Exception {
        expectBadRequest("""
                {"module": "a", "metric": "LINES", "threshold": 80}
                """);
    }

    @Test
    void should_reject_non_positive_threshold() throws Exception {
        expectBadRequest("""
                {"module": "a", "metric": "TEST_COVERAGE", "threshold": 0}
                """);
    }

    @Test
    void should_reject_missing_threshold() throws Exception {
        expectBadRequest("""
                {"module": "a", "metric": "TEST_COVERAGE"}
                """);
    }

    @Test
    void should_reject_malformed_json() throws Exception {
        expectBadRequest("{not json");
    }

    private void expectBadRequest(String body) throws Exception {
        mockMvc.perform(post("/cards").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(notNullValue()));
    }
}
