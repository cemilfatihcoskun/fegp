package com.fatih.fegp.residence.domain;

public class Residence {
    private final long residenceId;
    private final String city;
    private final String district;
    private final String neighborhood;
    private final boolean active;

    public Residence(long residenceId, String city, String district, String neighborhood, boolean active) {
        if (residenceId <= 0 || invalidAddressPart(city) || invalidAddressPart(district)
                || invalidAddressPart(neighborhood)) {
            throw new ResidenceErrors.ResidenceIllegalArgumentRegister();
        }
        this.residenceId = residenceId;
        this.city = city;
        this.district = district;
        this.neighborhood = neighborhood;
        this.active = active;
    }

    private static boolean invalidAddressPart(String value) {
        return value == null || value.isBlank() || value.length() > 100;
    }

    public long getResidenceId() {
        return residenceId;
    }

    public String getCity() {
        return city;
    }

    public String getDistrict() {
        return district;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public boolean isActive() {
        return active;
    }

    public void requireActive() {
        if (!isActive()) {
            throw new ResidenceErrors.ResidenceInactive(residenceId);
        }
    }
}
