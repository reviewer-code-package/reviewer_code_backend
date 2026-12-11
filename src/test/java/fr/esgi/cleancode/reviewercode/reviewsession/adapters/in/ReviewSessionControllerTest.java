package fr.esgi.cleancode.reviewercode.reviewsession.adapters.in;

import fr.esgi.cleancode.reviewercode.fixtures.FixedClockConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(FixedClockConfiguration.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ReviewSessionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_start_today_session_with_due_cards_when_no_body_is_sent() throws Exception {
        createCard();

        mockMvc.perform(post("/review-sessions"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.date").value(FixedClockConfiguration.TODAY))
                .andExpect(jsonPath("$.cards.length()").value(1))
                .andExpect(jsonPath("$.cards[0].level").value("LEVEL_1"));
    }

    @Test
    void should_start_session_at_requested_date() throws Exception {
        mockMvc.perform(post("/review-sessions").contentType(MediaType.APPLICATION_JSON).content("""
                        {"date": "2026-04-01"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.date").value("2026-04-01"));
    }

    @Test
    void should_start_today_session_when_body_has_no_date() throws Exception {
        mockMvc.perform(post("/review-sessions").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.date").value(FixedClockConfiguration.TODAY));
    }

    @Test
    void should_refuse_a_second_session_the_same_day() throws Exception {
        mockMvc.perform(post("/review-sessions")).andExpect(status().isCreated());

        mockMvc.perform(post("/review-sessions"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    private void createCard() throws Exception {
        mockMvc.perform(post("/cards").contentType(MediaType.APPLICATION_JSON).content("""
                {"module": "src/A.java", "metric": "TEST_COVERAGE", "threshold": 80}
                """)).andExpect(status().isCreated());
    }
}
