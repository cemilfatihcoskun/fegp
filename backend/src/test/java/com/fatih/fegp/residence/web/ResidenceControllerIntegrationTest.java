package com.fatih.fegp.residence.web;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ResidenceControllerIntegrationTest {
    private static final String RESIDENCES = "/api/residences";
    private static final String RESIDENCE = RESIDENCES + "/{residenceId}";
    private static final int ID = 91001;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateReadUpdateAndDeleteResidence() throws Exception {
        create(ID, true);
        mockMvc.perform(get(RESIDENCE, ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Ankara"));

        mockMvc.perform(put(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(ID, "Izmir", true)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Izmir"));
        entityManager.flush();
        entityManager.clear();
        mockMvc.perform(get(RESIDENCE, ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Izmir"));

        mockMvc.perform(delete(RESIDENCE, ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Izmir"));
        entityManager.flush();
        entityManager.clear();
        mockMvc.perform(get(RESIDENCE, ID)).andExpect(status().isNotFound());
        mockMvc.perform(delete(RESIDENCE, ID)).andExpect(status().isNotFound());
    }

    @Test
    void shouldPaginateInIdOrderAndIncludeInactiveResidences() throws Exception {
        create(ID + 1, false);
        create(ID, true);

        mockMvc.perform(get(RESIDENCES).param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].residenceId").value(ID));
        mockMvc.perform(get(RESIDENCES).param("page", "1").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].residenceId").value(ID + 1))
                .andExpect(jsonPath("$[0].active").value(false));
        mockMvc.perform(get(RESIDENCE, ID + 1)).andExpect(status().isUnprocessableContent());
        mockMvc.perform(put(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(ID + 1, "Ankara", true)))
                .andExpect(status().isOk());
        mockMvc.perform(get(RESIDENCE, ID + 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    void shouldRejectDuplicateWithoutOverwritingExistingAddress() throws Exception {
        create(ID, true);
        mockMvc.perform(post(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(ID, "Izmir", true)))
                .andExpect(status().isUnprocessableContent());
        mockMvc.perform(get(RESIDENCE, ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Ankara"));
    }

    @Test
    void shouldRejectInvalidAddressAndUpdateOfMissingResidence() throws Exception {
        mockMvc.perform(post(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(ID, "", true)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.violations[0].field").value("city"));
        mockMvc.perform(put(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(ID, "Ankara", true)))
                .andExpect(status().isNotFound());
    }

    private void create(int residenceId, boolean active) throws Exception {
        mockMvc.perform(post(RESIDENCES).contentType(MediaType.APPLICATION_JSON)
                        .content(payload(residenceId, "Ankara", active)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.residenceId").value(residenceId));
    }

    private String payload(int residenceId, String city, boolean active) {
        return """
                {
                    "residenceId": %d,
                    "city": "%s",
                    "district": "Cankaya",
                    "neighborhood": "Kizilay",
                    "active": %b
                }
                """.formatted(residenceId, city, active);
    }
}
