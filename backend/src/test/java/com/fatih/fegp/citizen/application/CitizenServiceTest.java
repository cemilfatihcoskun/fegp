package com.fatih.fegp.citizen.application;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenRepository;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CitizenServiceTest {
    @Mock
    private CitizenRepository citizenRepository;

    @Mock
    private CitizenService citizenService;

    @BeforeEach
    public void setUp() {
        citizenService = new CitizenService(citizenRepository);
    }

    @Test
    public void givenCitizenIdNotExists_whenSave_thenSavesCitizen() {
        Citizen citizen = new Citizen(
                "10000000146",
                "Ali",
                "Baba",
                Instant.parse("2000-01-01T00:00:00+03:00"),
                CitizenStatus.ACTIVE
        );

        assertDoesNotThrow( () -> {
            citizenRepository.save(citizen);
        });;
    }

    @Test
    public void givenCitizenIdExists_whenSave_thenThrowsCitizenAlreadyExists() {
        String citizenId = "10000000146";
        Citizen citizen = new Citizen(
                citizenId,
                "Ali",
                "Baba",
                Instant.parse("2000-01-01T00:00:00+03:00"),
                CitizenStatus.ACTIVE
        );

        when(citizenRepository.existsByCitizenId(citizenId)).thenReturn(true);

        assertThrows(CitizenErrors.CitizenAlreadyExists.class, () -> {
            citizenService.save(citizen);
        });

    }
}
