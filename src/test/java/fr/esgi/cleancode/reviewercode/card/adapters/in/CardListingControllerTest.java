package fr.esgi.cleancode.reviewercode.card.adapters.in;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CardListingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void createCards() throws Exception {
        createCard("src/Back.java", "back");
        createCard("src/Front.ts", "front");
        createCard("src/Shared.kt", "back", "front");
    }

    @Test
    void should_list_every_card_without_tags() throws Exception {
        mockMvc.perform(get("/cards"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void should_list_cards_having_at_least_one_of_the_tags() throws Exception {
        mockMvc.perform(get("/cards").param("tags", "back"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].module", containsInAnyOrder("src/Back.java", "src/Shared.kt")))
                .andExpect(jsonPath("$[0].level").value("LEVEL_1"));
    }

    @Test
    void should_accept_several_tags() throws Exception {
        mockMvc.perform(get("/cards").param("tags", "back").param("tags", "front"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    private void createCard(String module, String... tags) throws Exception {
        String tagsJson = String.join("\",\"", tags);
        mockMvc.perform(post("/cards").contentType(MediaType.APPLICATION_JSON).content("""
                {"module": "%s", "metric": "TEST_COVERAGE", "threshold": 80, "tags": ["%s"]}
                """.formatted(module, tagsJson))).andExpect(status().isCreated());
    }
}
