package com.fatih.fegp.residence.domain;

import jakarta.persistence.*;

import java.util.Objects;

@Table(name = "addresses")
@Entity
public class Address {
    @Id
    private String id;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "district", nullable = false)
    private String district;

    @Column(name = "neighborhood", nullable = false)
    private String neighborhood;

    @Column(name = "street", nullable = false)
    private String street;

    @Column(name = "exterior_door", nullable = false)
    private String exteriorDoor;

    @Column(name = "interior_door")
    private String interiorDoor;

    @Enumerated(EnumType.STRING)
    @Column(name = "address_type", nullable = false)
    private AddressType addressType;

    protected Address() {
    }

    private Address(String id,
                    String city,
                    String district,
                    String neighborhood,
                    String street,
                    String exteriorDoor,
                    String interiorDoor,
                    AddressType addressType) {

        if (!validateId(id)) {
            throw AddressErrors.invalidId(id);
        }

        this.id = id.trim();
        update(city, district, neighborhood, street, exteriorDoor, interiorDoor, addressType);
    }

    public static Address create(String id,
                                 String city,
                                 String district,
                                 String neighborhood,
                                 String street,
                                 String exteriorDoor,
                                 String interiorDoor,
                                 AddressType addressType) {
        return new Address(id, city, district, neighborhood, street, exteriorDoor, interiorDoor, addressType);
    }

    public void update(String city,
                       String district,
                       String neighborhood,
                       String street,
                       String exteriorDoor,
                       String interiorDoor,
                       AddressType addressType) {

        if (city == null || city.isBlank()) {
            throw AddressErrors.emptyCity();
        }

        if (district == null || district.isBlank()) {
            throw AddressErrors.emptyDistrict();
        }

        if (neighborhood == null || neighborhood.isBlank()) {
            throw AddressErrors.emptyNeighborhood();
        }

        if (street == null || street.isBlank()) {
            throw AddressErrors.emptyStreet();
        }

        if (exteriorDoor == null || exteriorDoor.isBlank()) {
            throw AddressErrors.emptyExteriorDoor();
        }

        if (addressType == null) {
            throw AddressErrors.emptyAddressType();
        }

        this.city = city.trim();
        this.district = district.trim();
        this.neighborhood = neighborhood.trim();
        this.street = street.trim();
        this.exteriorDoor = exteriorDoor.trim();
        this.interiorDoor = interiorDoor;
        this.addressType = addressType;
    }

    public static boolean validateId(String id) {
        return  id != null &&
                id.trim().matches("\\d{10}");
    }

    public String getId() {
        return id;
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

    public String getInteriorDoor() {
        return interiorDoor;
    }

    public AddressType getAddressType() {
        return addressType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Address other)) {
            return false;
        }

        if (this.id == null || other.id == null) {
            return false;
        }

        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
