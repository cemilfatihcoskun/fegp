package com.fatih.fegp.residence.web;

import com.fatih.fegp.residence.domain.Residence;

public record ResidenceResponse(
        long residenceId,
        String city,
        String district,
        String neighborhood,
        boolean active
) {
    public static ResidenceResponse from(Residence residence) {
        return new ResidenceResponse(
                residence.getResidenceId(),
                residence.getCity(),
                residence.getDistrict(),
                residence.getNeighborhood(),
                residence.isActive()
        );
    }
}
