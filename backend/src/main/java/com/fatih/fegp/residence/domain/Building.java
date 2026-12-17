package com.fatih.fegp.residence.domain;

import jakarta.persistence.*;
import org.springframework.data.domain.Persistable;

import java.util.Objects;

@Entity
@Table(name = "buildings")
public class Building implements Persistable<String> {
    @Id
    @Column(name = "id", nullable = false, length = 10, updatable = false)
    private String id;

    @Column(name = "name", length = 64)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 16)
    private BuildingCategory category;

    @Column(name = "city", nullable = false, length = 32)
    private String city;

    @Column(name = "district", nullable = false, length = 32)
    private String district;

    @Column(name = "neighborhood", nullable = false, length = 64)
    private String neighborhood;

    @Column(name = "street", nullable = false, length = 64)
    private String street;

    @Column(name = "exterior_door", nullable = false, length = 8)
    private String exteriorDoor;

    @Column(name = "latitude", nullable = false)
    private double latitude;

    @Column(name = "longitude", nullable = false)
    private double longitude;

    @Transient
    private boolean newBuilding = true;

    protected Building() {
    }

    public static Building create(String id, String name, BuildingCategory category, String city,
                                  String district, String neighborhood, String street, String exteriorDoor,
                                  double latitude, double longitude) {
        Building building = new Building();
        building.id = requiredText(id, "id", 10);
        building.update(name, category, city, district, neighborhood, street, exteriorDoor, latitude, longitude);
        return building;
    }

    public void update(String name, BuildingCategory category, String city, String district,
                       String neighborhood, String street, String exteriorDoor, double latitude, double longitude) {
        if (name != null && name.length() > 64) {
            throw BuildingErrors.invalidField("name");
        }
        if (category == null) {
            throw BuildingErrors.invalidField("category");
        }
        String validCity = requiredText(city, "city", 32);
        String validDistrict = requiredText(district, "district", 32);
        String validNeighborhood = requiredText(neighborhood, "neighborhood", 64);
        String validStreet = requiredText(street, "street", 64);
        String validExteriorDoor = requiredText(exteriorDoor, "exteriorDoor", 8);

        this.name = name;
        this.category = category;
        this.city = validCity;
        this.district = validDistrict;
        this.neighborhood = validNeighborhood;
        this.street = validStreet;
        this.exteriorDoor = validExteriorDoor;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    private static String requiredText(String value, String field, int maxLength) {
        if (value == null || value.isBlank() || value.trim().length() > maxLength) {
            throw BuildingErrors.invalidField(field);
        }
        return value.trim();
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return newBuilding;
    }

    @PostPersist
    @PostLoad
    private void markPersisted() {
        newBuilding = false;
    }

    public String getName() {
        return name;
    }

    public BuildingCategory getCategory() {
        return category;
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

    public String getStreet() {
        return street;
    }

    public String getExteriorDoor() {
        return exteriorDoor;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    @Override
    public boolean equals(Object other) {
        return this == other || (other instanceof Building building && id != null && id.equals(building.id));
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
