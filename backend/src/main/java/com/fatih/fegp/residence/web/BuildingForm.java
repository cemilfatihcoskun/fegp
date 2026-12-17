package com.fatih.fegp.residence.web;

import com.fatih.fegp.residence.application.BuildingData;
import com.fatih.fegp.residence.domain.BuildingCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BuildingForm {
    private String id;
    @Size(max = 64)
    private String name;
    @NotNull
    private BuildingCategory category;
    @NotBlank
    @Size(max = 32)
    private String city;
    @NotBlank
    @Size(max = 32)
    private String district;
    @NotBlank
    @Size(max = 64)
    private String neighborhood;
    @NotBlank
    @Size(max = 64)
    private String street;
    @NotBlank
    @Size(max = 8)
    private String exteriorDoor;
    @NotNull
    private Double latitude;
    @NotNull
    private Double longitude;

    public static BuildingForm from(BuildingData building) {
        BuildingForm form = new BuildingForm();
        form.setId(building.id());
        form.setName(building.name());
        form.setCategory(building.category());
        form.setCity(building.city());
        form.setDistrict(building.district());
        form.setNeighborhood(building.neighborhood());
        form.setStreet(building.street());
        form.setExteriorDoor(building.exteriorDoor());
        form.setLatitude(building.latitude());
        form.setLongitude(building.longitude());
        return form;
    }

    public BuildingData toData() {
        return new BuildingData(id, name, category, city, district, neighborhood, street, exteriorDoor,
                latitude, longitude);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BuildingCategory getCategory() {
        return category;
    }

    public void setCategory(BuildingCategory category) {
        this.category = category;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getExteriorDoor() {
        return exteriorDoor;
    }

    public void setExteriorDoor(String exteriorDoor) {
        this.exteriorDoor = exteriorDoor;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
