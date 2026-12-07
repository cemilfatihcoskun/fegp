package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.domain.CitizenStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.Instant;

public record CitizenRequestDto(
        @NotNull(message = "Citizen ID is required.")
        @Pattern(regexp = "\\d{11}", message = "Citizen ID must be 11 digits.")
        String citizenId,

        @NotBlank(message = "First name is required.")
        String firstName,

        @NotBlank(message = "Last name is required.")
        String lastName,

        @NotNull(message = "Birth date is required.")
        @Past(message = "Birth date must be in the past.")
        Instant birthDate,

        @NotNull(message = "Status is required.")
        CitizenStatus status) {
}
