package com.fatih.fegp.citizen;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import com.fatih.fegp.common.error.domain.BusinessRuleException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class CitizenTest {
    private static final String VALID_ID = "10000000146";
    private static final Instant VALID_BIRTHDATE = Instant.parse("2000-01-01T00:00:00+03:00");
    private static final CitizenStatus VALID_STATUS = CitizenStatus.ACTIVE;

    @Test
    @DisplayName("Given valid citizen id, when validate, then return true.")
    void validId() {
        Assertions.assertTrue(Citizen.validateId(VALID_ID));
    }

    @Test
    @DisplayName("Given invalid citizen id, when validate, then return false.")
    void invalidId() {
        assertFalse(Citizen.validateId("2"));
    }

    @Test
    @DisplayName("Given a blank first name, when validate, then throw an exception.")
    void blankFirstName() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "", "Baba", VALID_BIRTHDATE, VALID_STATUS);
        });

        Assertions.assertEquals(CitizenErrors.CITIZEN_BLANK_FIRST_NAME, e.getCode());
    }

    @Test
    @DisplayName("Given a blank last name, when validate, then throw an exception.")
    void blankLastName() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "Ali", "", VALID_BIRTHDATE, VALID_STATUS);
        });

        assertEquals(CitizenErrors.CITIZEN_BLANK_LAST_NAME, e.getCode());
    }

    @Test
    @DisplayName("Given empty status, when creating a citizen, then throw an exception.")
    void emptyStatus() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "Ali", "Baba", VALID_BIRTHDATE, null);
        });

        assertEquals(CitizenErrors.CITIZEN_INVALID_STATUS, e.getCode());
    }

    @Test
    @DisplayName("Given an empty birth date, when creating a citizen, then throw an exception.")
    void emptyBirthDate() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "Ali", "Baba", null, VALID_STATUS);
        });

        assertEquals(CitizenErrors.CITIZEN_EMPTY_BIRTHDAY, e.getCode());
    }

    @Test
    @DisplayName("Given a birthday before 150 years, when creating a citizen, then throw an exception.")
    void tooOldBirthDate() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "Ali", "Baba", Instant.parse("1500-01-01T00:00:00+03:00"), VALID_STATUS);
        });

        assertEquals(CitizenErrors.CITIZEN_TOO_OLD, e.getCode());
    }

    @Test
    @DisplayName("Given a future birthday, when creating a citizen, then throw an exception.")
    void futureBirthday() {
        BusinessRuleException e = assertThrows(BusinessRuleException.class, () -> {
            Citizen.create(VALID_ID, "Ali", "Baba", Instant.parse("3000-01-01T00:00:00+03:00"), VALID_STATUS);
        });

        assertEquals(CitizenErrors.CITIZEN_FUTURE_BIRTHDAY, e.getCode());
    }
}
