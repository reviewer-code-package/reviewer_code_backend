package fr.esgi.cleancode.reviewercode.metric.adapters.in;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class MetricControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_return_metrics_with_their_comparison_direction() throws Exception {
        mockMvc.perform(get("/metrics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[0].code").value("TEST_COVERAGE"))
                .andExpect(jsonPath("$[0].label").value("Couverture de test"))
                .andExpect(jsonPath("$[0].unit").value("%"))
                .andExpect(jsonPath("$[0].comparison").value("AT_LEAST"))
                .andExpect(jsonPath("$[1].code").value("CYCLOMATIC_COMPLEXITY"))
                .andExpect(jsonPath("$[1].comparison").value("AT_MOST"));
    }
}
