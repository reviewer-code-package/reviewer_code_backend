package fr.esgi.cleancode.reviewercode.evaluation.adapters.in;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class MeasureEvaluationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_compare_measure_with_threshold() throws Exception {
        String cardId = createComplexityCard();

        mockMvc.perform(post("/cards/{cardId}/evaluation", cardId)
                        .contentType(MediaType.APPLICATION_JSON).content("{\"measuredValue\": 12}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.measuredValue").value(12))
                .andExpect(jsonPath("$.threshold").value(10))
                .andExpect(jsonPath("$.comparison").value("AT_MOST"))
                .andExpect(jsonPath("$.deviationRate").value(0.2))
                .andExpect(jsonPath("$.conformity").value("MINOR_DEVIATION"));
    }

    @Test
    void should_reject_negative_measure() throws Exception {
        String cardId = createComplexityCard();

        mockMvc.perform(post("/cards/{cardId}/evaluation", cardId)
                        .contentType(MediaType.APPLICATION_JSON).content("{\"measuredValue\": -1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void should_return_not_found_for_unknown_card() throws Exception {
        mockMvc.perform(post("/cards/{cardId}/evaluation", UUID.randomUUID())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"measuredValue\": 1}"))
                .andExpect(status().isNotFound());
    }

    private String createComplexityCard() throws Exception {
        String body = mockMvc.perform(post("/cards").contentType(MediaType.APPLICATION_JSON).content("""
                        {"module": "src/A.java", "metric": "CYCLOMATIC_COMPLEXITY", "threshold": 10}
                        """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.id");
    }
}
