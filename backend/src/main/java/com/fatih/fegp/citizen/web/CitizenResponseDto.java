package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenStatus;

import java.time.Instant;

public record CitizenResponseDto(String citizenId, String firstName, String lastName, Instant birthDate,
                                 CitizenStatus status) {
    public static CitizenResponseDto from(Citizen citizen) {
        return new CitizenResponseDto(
                citizen.getCitizenId(),
                citizen.getFirstName(),
                citizen.getLastName(),
                citizen.getBirthDate(),
                citizen.getStatus()
        );
    }
}
