package fr.esgi.cleancode.reviewercode.card.adapters.in;

import com.jayway.jsonpath.JsonPath;
import fr.esgi.cleancode.reviewercode.fixtures.FixedClockConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(FixedClockConfiguration.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CardReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_record_a_review_and_return_its_outcome() throws Exception {
        String cardId = createCard();
        startReviewSession();

        mockMvc.perform(patch("/cards/{cardId}/review", cardId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "measuredValue": 90,
                                    "forceConformity": false
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.card.id").value(cardId))
                .andExpect(jsonPath("$.card.level").value("LEVEL_2"))
                .andExpect(jsonPath("$.evaluation.measuredValue").value(90))
                .andExpect(jsonPath("$.evaluation.threshold").value(80))
                .andExpect(jsonPath("$.evaluation.conformity").value("CONFORM"))
                .andExpect(jsonPath("$.previousLevel").value("LEVEL_1"))
                .andExpect(jsonPath("$.waived").value(false));
    }

    private String createCard() throws Exception {
        String response = mockMvc.perform(post("/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "module": "src/A.java",
                                    "metric": "TEST_COVERAGE",
                                    "threshold": 80
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return JsonPath.read(response, "$.id");
    }

    private void startReviewSession() throws Exception {
        mockMvc.perform(post("/review-sessions"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cards.length()").value(1));
    }
}
