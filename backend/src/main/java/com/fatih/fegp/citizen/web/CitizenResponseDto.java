package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenStatus;

import java.time.LocalDate;

public record CitizenResponseDto(String id, String firstName, String lastName, LocalDate birthDate,
                                 CitizenStatus status) {
    public static CitizenResponseDto from(Citizen citizen) {
        return new CitizenResponseDto(
                citizen.getId(),
                citizen.getFirstName(),
                citizen.getLastName(),
                citizen.getBirthDate(),
                citizen.getStatus()
        );
    }
}
