package com.fatih.fegp.citizen.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CitizenTest {
    @Test
    public void givenValidCitizenId_whenValidateCitizenId_thenReturnsTrue() {
        long citizenId = 10000000146L;
        boolean isValid = Citizen.validateCitizenId(citizenId);
        assertTrue(isValid);
    }

    @Test
    public void givenInvalidCitizenId_whenValidateCitizenId_thenThrowsIllegalIdException() {
        assertThrows(CitizenErrors.CitizenInvalidCitizenId.class, () -> {
            new Citizen(
                    "100",
                    "Ali",
                    "Baba",
                    Instant.parse("2020-01-01T00:00:00+03:00"),
                    CitizenStatus.ACTIVE
            );
        });
    }

    @Test
    public void givenBlankName_whenSetName_thenThrowsCitizenNameBlankException() {
        assertThrows(CitizenErrors.CitizenNameBlank.class, () -> {
            new Citizen(
                    "10000000146",
                    "",
                    "Baba",
                    Instant.parse("2020-01-01T00:00:00+03:00"),
                    CitizenStatus.ACTIVE
            );
        });
    }

    @Test
    public void givenInvalidStatus_whenSetStatus_thenThrowsInvalidStatusException() {
        assertThrows(CitizenErrors.CitizenInvalidStatus.class, () -> {
            new Citizen(
                    "10000000146",
                    "Ali",
                    "Baba",
                    Instant.parse("2020-01-01T00:00:00+03:00"),
                    "test"
            );
        });
    }
}
