package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.domain.CitizenStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record CitizenRequestDto(
        @NotNull(message = "Citizen ID is required.")
        @Positive(message = "Citizen ID must be positive.")
        String citizenId,

        @NotBlank(message = "First name is required.")
        String firstName,

        @NotBlank(message = "Last name is required.")
        String lastName,

        @NotBlank(message = "Birth date is required.")
        Instant birthDate,

        @NotNull(message = "Status is required.")
        CitizenStatus status) {
}
