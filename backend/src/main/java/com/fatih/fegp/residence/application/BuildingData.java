package com.fatih.fegp.residence.application;

import com.fatih.fegp.residence.domain.Building;
import com.fatih.fegp.residence.domain.BuildingCategory;

public record BuildingData(String id, String name, BuildingCategory category, String city, String district,
                           String neighborhood, String street, String exteriorDoor, Double latitude, Double longitude) {
    static BuildingData from(Building building) {
        return new BuildingData(building.getId(), building.getName(), building.getCategory(), building.getCity(),
                building.getDistrict(), building.getNeighborhood(), building.getStreet(), building.getExteriorDoor(),
                building.getLatitude(), building.getLongitude());
    }
}
