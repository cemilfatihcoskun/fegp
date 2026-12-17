package com.fatih.fegp.residence;

import com.fatih.fegp.residence.application.BuildingData;
import com.fatih.fegp.residence.application.BuildingService;
import com.fatih.fegp.residence.domain.BuildingCategory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BuildingControllerIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Autowired
    private BuildingService buildingService;

    @Test
    @Transactional
    void filtersBuildingsByAddressBeforePaging() throws Exception {
        buildingService.create(new BuildingData("GLIST00001", "First Building", BuildingCategory.RESIDENCE,
                "SearchFixture", "District", "Neighborhood", "Street", "1", 39.0, 32.0));
        buildingService.create(new BuildingData("GLIST00002", "Second Building", BuildingCategory.RESIDENCE,
                "SearchFixture", "District", "Neighborhood", "Street", "2", 39.0, 32.0));
        buildingService.create(new BuildingData("GLIST00003", "Unmatched Building", BuildingCategory.RESIDENCE,
                "Other City", "District", "Neighborhood", "Street", "3", 39.0, 32.0));

        mvc.perform(get("/buildings").param("q", "searchfixture").param("limit", "1").param("page", "1")
                        .header("HX-Request", "true"))
                .andExpect(status().isOk())
                .andExpect(view().name("buildings/index :: results"))
                .andExpect(content().string(containsString("Second Building")))
                .andExpect(content().string(not(containsString("First Building"))))
                .andExpect(content().string(not(containsString("Unmatched Building"))));
    }

    @Test
    void managesBuildingAndKeepsLanguageAcrossPages() throws Exception {
        String id = "BLDG000001";
        MockHttpSession session = new MockHttpSession();

        mvc.perform(get("/buildings/new").session(session).param("lang", "en"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("New building")));

        mvc.perform(buildingForm(post("/buildings"), id, "First Building").session(session))
                .andExpect(redirectedUrl("/buildings/" + id));
        try {
            mvc.perform(get("/buildings").session(session))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("First Building")));

            mvc.perform(get("/buildings/{id}", id).session(session))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("First Building")))
                    .andExpect(content().string(containsString(">Residence</dd>")));

            mvc.perform(buildingForm(post("/buildings"), id, "Duplicate").session(session))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("A building with this ID already exists.")));

            mvc.perform(get("/buildings/{id}/edit", id).session(session))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("First Building")));

            mvc.perform(buildingForm(post("/buildings/{id}", id), "OTHERID", "Updated Building").session(session))
                    .andExpect(redirectedUrl("/buildings/" + id));

            mvc.perform(get("/buildings/{id}", id).session(session))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("Updated Building")));
        } finally {
            mvc.perform(post("/buildings/{id}/delete", id).session(session))
                    .andExpect(redirectedUrl("/buildings"));
        }

        mvc.perform(get("/buildings/{id}", id).session(session))
                .andExpect(status().isNotFound());
    }

    private MockHttpServletRequestBuilder buildingForm(MockHttpServletRequestBuilder request, String id, String name) {
        return request.param("id", id)
                .param("name", name)
                .param("category", "RESIDENCE")
                .param("city", "Ankara")
                .param("district", "Cankaya")
                .param("neighborhood", "Bahcelievler")
                .param("street", "First Street")
                .param("exteriorDoor", "12")
                .param("latitude", "39.925")
                .param("longitude", "32.836");
    }
}
