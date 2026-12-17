package com.fatih.fegp.residence;

import com.fatih.fegp.common.error.domain.DomainException;
import com.fatih.fegp.residence.domain.Building;
import com.fatih.fegp.residence.domain.BuildingCategory;
import com.fatih.fegp.residence.domain.BuildingErrors;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {
    @Test
    void createsBuildingWithOptionalNameAndTrimsAddressFields() {
        Building building = Building.create(" 0000000001 ", null, BuildingCategory.RESIDENCE,
                " Ankara ", "Cankaya", "Bahcelievler", "First Street", "12", 39.925, 32.836);

        assertEquals("0000000001", building.getId());
        assertNull(building.getName());
        assertEquals("Ankara", building.getCity());
    }

    @Test
    void rejectsInvalidId() {
        var error = assertThrows(DomainException.class,
                () -> Building.create("12345678901", null, BuildingCategory.RESIDENCE,
                        "Ankara", "Cankaya", "Bahcelievler", "First Street", "12", 39.925, 32.836));

        assertEquals(BuildingErrors.BUILDING_INVALID_FIELD, error.getCode());
    }

    @Test
    void keepsExistingValuesWhenUpdateIsInvalid() {
        Building building = Building.create("0000000001", "First Building", BuildingCategory.RESIDENCE,
                "Ankara", "Cankaya", "Bahcelievler", "First Street", "12", 39.925, 32.836);

        var error = assertThrows(DomainException.class,
                () -> building.update("Updated Building", BuildingCategory.WORKPLACE,
                        "Istanbul", "Kadikoy", "Moda", "First Street", "", 41.0, 29.0));

        assertEquals(BuildingErrors.BUILDING_INVALID_FIELD, error.getCode());
        assertEquals("First Building", building.getName());
        assertEquals(BuildingCategory.RESIDENCE, building.getCategory());
        assertEquals("Ankara", building.getCity());
    }
}
