package com.fatih.fegp.residence.domain;

import com.fatih.fegp.common.error.domain.DomainException;

public final class BuildingErrors {
    public static final String BUILDING_INVALID_FIELD = "BUILDING_INVALID_FIELD";
    public static final String BUILDING_NOT_FOUND = "BUILDING_NOT_FOUND";
    public static final String BUILDING_ALREADY_EXISTS = "BUILDING_ALREADY_EXISTS";
    public static final String BUILDING_IN_USE = "BUILDING_IN_USE";

    private BuildingErrors() {
    }

    public static DomainException invalidField(String field) {
        return new DomainException(BUILDING_INVALID_FIELD, "Invalid building field: %s.".formatted(field));
    }

    public static DomainException notFound() {
        return new DomainException(BUILDING_NOT_FOUND, "Building not found.");
    }

    public static DomainException alreadyExists() {
        return new DomainException(BUILDING_ALREADY_EXISTS, "A building with this ID already exists.");
    }

    public static DomainException inUse() {
        return new DomainException(BUILDING_IN_USE, "A residence record refers to this building.");
    }
}
