package com.fatih.fegp.citizen;

import com.fatih.fegp.citizen.application.CitizenService;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CitizenControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CitizenService citizenService;

    @Test
    void filtersThenPaginatesCitizenSearchForHtmxAndFullPages() throws Exception {
        var birthDate = Instant.parse("2000-01-01T00:00:00Z");
        citizenService.insert("10000000078", "First", "SearchFixture", birthDate, CitizenStatus.ACTIVE);
        citizenService.insert("10000000146", "Second", "SearchFixture", birthDate, CitizenStatus.ACTIVE);

        mockMvc.perform(get("/citizens").param("q", "searchfixture").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("First SearchFixture")))
                .andExpect(content().string(not(containsString("Second SearchFixture"))));

        mockMvc.perform(get("/citizens").param("q", "searchfixture").param("limit", "1").param("page", "1")
                        .header("HX-Request", "true"))
                .andExpect(status().isOk())
                .andExpect(view().name("citizens/index :: results"))
                .andExpect(content().string(containsString("Second SearchFixture")))
                .andExpect(content().string(not(containsString("First SearchFixture"))));
    }

    @Test
    void shouldCreateAndDisplayCitizen() throws Exception {
        String id = "10000000146";

        mockMvc.perform(post("/citizens")
                        .param("id", id)
                        .param("firstName", "Ali")
                        .param("lastName", "Baba")
                        .param("birthDate", "2000-01-01")
                        .param("status", "ACTIVE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/citizens/" + id));

        mockMvc.perform(get("/citizens/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Ali Baba")))
                .andExpect(content().string(containsString("2000-01-01")));

        mockMvc.perform(get("/citizens/{id}/edit", id))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("value=\"2000-01-01\"")));

        mockMvc.perform(post("/citizens/{id}", id)
                        .param("id", "10000000000")
                        .param("firstName", "Veli")
                        .param("lastName", "Baba")
                        .param("birthDate", "2000-01-01")
                        .param("status", "SUSPENDED"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/citizens/" + id));

        mockMvc.perform(get("/citizens/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Veli Baba")))
                .andExpect(content().string(containsString("Askıda")));
    }

    @Test
    void shouldRenderFormAgainWhenBirthDateCannotBeBound() throws Exception {
        mockMvc.perform(post("/citizens")
                        .param("id", "10000000146")
                        .param("firstName", "Ali")
                        .param("lastName", "Baba")
                        .param("birthDate", "invalid")
                        .param("status", "ACTIVE"))
                .andExpect(status().isOk())
                .andExpect(view().name("citizens/new"))
                .andExpect(model().attributeHasFieldErrors("form", "birthDate"))
                .andExpect(content().string(containsString("href=\"#birthDate\"")))
                .andExpect(content().string(containsString("aria-describedby=\"birthDate-error\"")))
                .andExpect(content().string(containsString("value=\"Ali\"")));
    }

    @Test
    void shouldReturn404WhenCitizenNotFound() throws Exception {
        mockMvc.perform(get("/citizens/100000000000"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("citizens/not-found"));
    }
}
