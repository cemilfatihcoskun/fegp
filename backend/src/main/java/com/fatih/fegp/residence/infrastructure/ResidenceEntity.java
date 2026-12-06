package com.fatih.fegp.residence.infrastructure;

import com.fatih.fegp.residence.domain.Residence;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "residences")
class ResidenceEntity {
    @Id
    @Column(name = "residence_id", updatable = false)
    private Long residenceId;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String district;

    @Column(nullable = false, length = 100)
    private String neighborhood;

    @Column(nullable = false)
    private boolean active;

    protected ResidenceEntity() {
    }

    Residence toDomain() {
        return new Residence(residenceId, city, district, neighborhood, active);
    }

    void updateFrom(Residence residence) {
        city = residence.getCity();
        district = residence.getDistrict();
        neighborhood = residence.getNeighborhood();
        active = residence.isActive();
    }
}
