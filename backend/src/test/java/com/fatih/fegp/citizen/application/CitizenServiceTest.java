package com.fatih.fegp.citizen.application;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import com.fatih.fegp.common.error.domain.BusinessRuleException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CitizenServiceTest {
    @Autowired
    private CitizenService citizenService;

    @Test
    @DisplayName("Given citizen does not exist, when saving, then do not throw an exception.")
    void givenCitizenIdNotExists_whenSave_thenSavesCitizen() {
        // Given
        String citizenId = "10000000146";
        String firstName = "Ali";
        String lastName = "Baba";
        Instant birthDate = Instant.parse("2000-01-01T00:00:00+03:00");
        CitizenStatus status = CitizenStatus.ACTIVE;

        // When
        Citizen created = citizenService.insert(citizenId, firstName, lastName, birthDate, status);

        // Then
        assertNotNull(created);
        Citizen found = citizenService.findByCitizenId(citizenId);
        assertNotNull(found);
        assertEquals(created.getCitizenId(), found.getCitizenId());
        assertEquals(created.getFirstName(), found.getFirstName());
        assertEquals(created.getLastName(), found.getLastName());
        assertEquals(created.getBirthDate(), found.getBirthDate());
        assertEquals(created.getStatus(), found.getStatus());
    }

    @Test
    @DisplayName("Given citizen exists, when saving, then throw an exception.")
    void shouldCitizenAlreadyExistsForSameCitizenId() {
        // Given
        String citizenId = "10000000146";
        String firstName = "Ali";
        String lastName = "Baba";
        Instant birthDate = Instant.parse("2000-01-01T00:00:00+03:00");
        CitizenStatus status = CitizenStatus.ACTIVE;
        citizenService.insert(citizenId, firstName, lastName, birthDate, status);

        // When
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            citizenService.insert(citizenId, firstName, lastName, birthDate, status);
        });

        // Then
        assertEquals(CitizenErrors.CITIZEN_ALREADY_EXISTS, e.getCode());
    }
}
