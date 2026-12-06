package com.fatih.fegp.residence.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ResidenceRequestDto(
        @NotNull @Positive Long residenceId,
        @NotBlank @Size(max = 100) String city,
        @NotBlank @Size(max = 100) String district,
        @NotBlank @Size(max = 100) String neighborhood,
        @NotNull Boolean active
) {
}
