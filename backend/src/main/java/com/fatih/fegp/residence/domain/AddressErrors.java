package com.fatih.fegp.residence.domain;

import com.fatih.fegp.common.error.domain.BusinessRuleException;
import com.fatih.fegp.common.error.domain.ResourceNotFoundException;

public class AddressErrors {
    public static final String ADDRESS_INVALID_ID = "ADDRESS_INVALID_ID";
    public static final String ADDRESS_NOT_FOUND = "ADDRESS_NOT_FOUND";
    public static final String ADDRESS_ALREADY_EXISTS = "ADDRESS_ALREADY_EXISTS";
    public static final String ADDRESS_EMPTY_CITY = "ADDRESS_EMPTY_CITY";
    public static final String ADDRESS_UNDEFINED_CITY = "ADDRESS_UNDEFINED_CITY";
    public static final String ADDRESS_EMPTY_DISTRICT = "ADDRESS_EMPTY_DISTRICT";
    public static final String ADDRESS_UNDEFINED_DISTRICT = "ADDRESS_UNDEFINED_DISTRICT";
    public static final String ADDRESS_EMPTY_NEIGHBORHOOD = "ADDRESS_EMPTY_NEIGHBORHOOD";
    public static final String ADDRESS_UNDEFINED_NEIGHBORHOOD = "ADDRESS_UNDEFINED_NEIGHBORHOOD";
    public static final String ADDRESS_EMPTY_STREET = "ADDRESS_EMPTY_STREET";
    public static final String ADDRESS_UNDEFINED_STREET = "ADDRESS_UNDEFINED_STREET";
    public static final String ADDRESS_EMPTY_EXTERIOR_DOOR = "ADDRESS_EMPTY_EXTERIOR_DOOR";
    public static final String ADDRESS_UNDEFINED_EXTERIOR_DOOR = "ADDRESS_UNDEFINED_EXTERIOR_DOOR";
    public static final String ADDRESS_EMPTY_INTERIOR_DOOR = "ADDRESS_EMPTY_INTERIOR_DOOR";
    public static final String ADDRESS_UNDEFINED_INTERIOR_DOOR = "ADDRESS_UNDEFINED_INTERIOR_DOOR";
    public static final String ADDRESS_EMPTY_ADDRESS_TYPE = "ADDRESS_EMPTY_ADDRESS_TYPE";

    private AddressErrors() {
    }

    public static ResourceNotFoundException notFound(String id) {
        return new ResourceNotFoundException(ADDRESS_NOT_FOUND, "Address with id %s is not found.".formatted(id));
    }

    public static BusinessRuleException alreadyExists(String id) {
        return new BusinessRuleException(ADDRESS_ALREADY_EXISTS, "Address with id %s already exists.".formatted(id));
    }

    public static BusinessRuleException invalidId(String id) {
        return new BusinessRuleException(ADDRESS_INVALID_ID, "Invalid address id %s.".formatted(id));
    }

    public static BusinessRuleException emptyCity() {
        return new BusinessRuleException(ADDRESS_EMPTY_CITY, "City is empty.");
    }

    public static BusinessRuleException undefinedCity(String city) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_CITY, "City %s is undefined.".formatted(city));
    }

    public static BusinessRuleException emptyDistrict() {
        return new BusinessRuleException(ADDRESS_EMPTY_DISTRICT, "District is empty.");
    }

    public static BusinessRuleException undefinedDistrict(String district) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_DISTRICT, "District %s is undefined.".formatted(district));
    }

    public static BusinessRuleException emptyNeighborhood() {
        return new BusinessRuleException(ADDRESS_EMPTY_NEIGHBORHOOD, "Neighborhood is empty.");
    }

    public static BusinessRuleException undefinedNeighborhood(String neighborhood) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_NEIGHBORHOOD, "Neighborhood %s is undefined.".formatted(neighborhood));
    }

    public static BusinessRuleException emptyStreet() {
        return new BusinessRuleException(ADDRESS_EMPTY_STREET, "Street is empty.");
    }

    public static BusinessRuleException undefinedStreet(String street) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_STREET, "Street %s is undefined.".formatted(street));
    }

    public static BusinessRuleException emptyExteriorDoor() {
        return new BusinessRuleException(ADDRESS_EMPTY_EXTERIOR_DOOR, "Exterior door is empty.");
    }

    public static BusinessRuleException undefinedExteriorDoor(String exteriorDoor) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_EXTERIOR_DOOR, "Exterior door %s is undefined.".formatted(exteriorDoor));
    }

    public static BusinessRuleException emptyInteriorDoor() {
        return new BusinessRuleException(ADDRESS_EMPTY_INTERIOR_DOOR, "Interior door is empty.");
    }

    public static BusinessRuleException undefinedInteriorDoor(String interiorDoor) {
        return new BusinessRuleException(ADDRESS_UNDEFINED_INTERIOR_DOOR, "Interior door %s is undefined.".formatted(interiorDoor));
    }

    public static BusinessRuleException emptyAddressType() {
        return new BusinessRuleException(ADDRESS_EMPTY_ADDRESS_TYPE, "Address type is empty.");
    }
}
