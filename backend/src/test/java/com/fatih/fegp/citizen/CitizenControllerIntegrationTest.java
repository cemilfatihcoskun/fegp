package com.fatih.fegp.citizen;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class CitizenControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAndRetrieveCitizen() throws Exception {
        String validId = "10000000146";
        Map<String, Object> payload = new LinkedHashMap<String, Object>();
        payload.put("id", validId);
        payload.put("firstName", "Ali");
        payload.put("lastName", "Baba");
        payload.put("birthDate", Instant.parse("2000-01-01T00:00:00Z"));
        payload.put("status", "ACTIVE");

        String requestBody = objectMapper.writeValueAsString(payload);

        mockMvc.perform(post("/api/citizens").contentType(MediaType.APPLICATION_JSON).content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Ali"));

        mockMvc.perform(get("/api/citizens/%s".formatted(validId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.birthDate").value("2000-01-01T00:00:00Z"));
    }

    @Test
    void shouldReturn404WhenCitizenNotFound() throws Exception {
        mockMvc.perform(get("/api/citizens/100000000000")).andExpect(status().isNotFound());
    }

}
