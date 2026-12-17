package com.fatih.fegp.citizen.domain;

import com.fatih.fegp.common.error.domain.DomainException;

public final class CitizenErrors {
    public static final String CITIZEN_INVALID_ID = "CITIZEN_INVALID_ID";
    public static final String CITIZEN_EMPTY_ID = "CITIZEN_EMPTY_ID";
    public static final String CITIZEN_NOT_FOUND = "CITIZEN_NOT_FOUND";
    public static final String CITIZEN_ALREADY_EXISTS = "CITIZEN_ALREADY_EXISTS";
    public static final String CITIZEN_INVALID_STATUS = "CITIZEN_INVALID_STATUS";
    public static final String CITIZEN_INACTIVE = "CITIZEN_INACTIVE";
    public static final String CITIZEN_ACTIVE = "CITIZEN_ACTIVE";
    public static final String CITIZEN_BLANK_FIRST_NAME = "CITIZEN_BLANK_FIRST_NAME" ;
    public static final String CITIZEN_BLANK_LAST_NAME = "CITIZEN_BLANK_LAST_NAME";
    public static final String CITIZEN_EMPTY_BIRTHDAY = "CITIZEN_EMPTY_BIRTHDAY";
    public static final String CITIZEN_TOO_OLD = "CITIZEN_TOO_OLD";
    public static final String CITIZEN_FUTURE_BIRTHDAY = "CITIZEN_FUTURE_BIRTHDAY";

    private CitizenErrors() {
    }

    public static DomainException notFound(String citizenId) {
        return new DomainException(CITIZEN_NOT_FOUND, "Citizen with citizenId %s is not found.".formatted(citizenId));
    }

    public static DomainException alreadyExists(String citizenId) {
        return new DomainException(CITIZEN_ALREADY_EXISTS, "Citizen with citizenId %s already exists.".formatted(citizenId));
    }

    public static DomainException inactive(String citizenId) {
        return new DomainException(CITIZEN_INACTIVE, "Citizen with citizenId %s is inactive.".formatted(citizenId));
    }

    public static DomainException active(String citizenId) {
        return new DomainException(CITIZEN_ACTIVE, "Citizen with citizenId %s is active.".formatted(citizenId));
    }

    public static DomainException invalidStatus() {
        return new DomainException(CITIZEN_INVALID_STATUS, "Invalid citizen status.");
    }

    public static DomainException emptyId() {
        return new DomainException(CITIZEN_EMPTY_ID, "Empty citizen id.");
    }

    public static DomainException invalidId(String citizenId) {
        return new DomainException(CITIZEN_INVALID_ID, "Invalid citizen id %s.".formatted(citizenId));
    }

    public static DomainException blankFirstName() {
        return new DomainException(CITIZEN_BLANK_FIRST_NAME, "First name is empty.");
    }

    public static DomainException blankLastName() {
        return new DomainException(CITIZEN_BLANK_LAST_NAME, "Last name is empty.");
    }

    public static DomainException emptyBirthdate() {
        return new DomainException(CITIZEN_EMPTY_BIRTHDAY, "Birthdate is empty.");
    }

    public static DomainException tooOldBirthdate() {
        return new DomainException(CITIZEN_TOO_OLD, "Birthdate is too old.");
    }

    public static DomainException futureBirthdate() {
        return new DomainException(CITIZEN_FUTURE_BIRTHDAY, "Birthdate cannot be in the future.");
    }
}
