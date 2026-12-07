package com.fatih.fegp.residence;

import com.fatih.fegp.common.error.domain.BusinessRuleException;
import com.fatih.fegp.residence.domain.Address;
import com.fatih.fegp.residence.domain.AddressErrors;
import com.fatih.fegp.residence.domain.AddressType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {
    private static final String ID = "1000000000";
    private static final String CITY = "A";
    private static final String DISTRICT = "A";
    private static final String NEIGHBORHOOD = "A";
    private static final String STREET = "A";
    private static final String EXTERIOR_DOOR = "A";
    private static final String INTERIOR_DOOR = "A";
    private static final AddressType ADDRESS_TYPE = AddressType.RESIDENCE;

    @Test
    @DisplayName("Given an empty id, then throw an exception.")
    void emptyId() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    "",
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_INVALID_ID, e.getCode());
    }

    @Test
    @DisplayName("Given an invalid 9 digit id, then throw an exception.")
    void nineDigitId() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    "123456789",
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_INVALID_ID, e.getCode());
    }

    @Test
    @DisplayName("Given an empty city, then throw an exception.")
    void emptyCity() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    null,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_CITY, e.getCode());
    }

    @Test
    @DisplayName("Given an empty district, then throw an exception.")
    void emptyDistrict() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    CITY,
                    "   ",
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_DISTRICT, e.getCode());
    }

    @Test
    @DisplayName("Given an empty neighborhood, then throw an exception.")
    void emptyNeighborhood() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    "",
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_NEIGHBORHOOD, e.getCode());
    }

    @Test
    @DisplayName("Given an empty street, then throw an exception.")
    void emptyStreet() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    "",
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_STREET, e.getCode());
    }

    @Test
    @DisplayName("Given an empty exterior door, then throw an exception.")
    void emptyExteriorDoor() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    null,
                    INTERIOR_DOOR,
                    ADDRESS_TYPE
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_EXTERIOR_DOOR, e.getCode());
    }

    @Test
    @DisplayName("Given an empty interior door, then do not throw an exception.")
    void emptyInterior() {
        assertDoesNotThrow(() -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    "",
                    ADDRESS_TYPE
            );
        });
    }

    @Test
    @DisplayName("Given an empty address type, then throw an exception.")
    void emptyAddressType() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                    null
            );
        });
        assertEquals(AddressErrors.ADDRESS_EMPTY_ADDRESS_TYPE, e.getCode());
    }


    @Test
    @DisplayName("Given a valid address, then does not throw an exception.")
    void validAddress() {
        assertDoesNotThrow(() -> {
            Address.create(
                    ID,
                    CITY,
                    DISTRICT,
                    NEIGHBORHOOD,
                    STREET,
                    EXTERIOR_DOOR,
                    INTERIOR_DOOR,
                   ADDRESS_TYPE
            );
        });
    }
}
