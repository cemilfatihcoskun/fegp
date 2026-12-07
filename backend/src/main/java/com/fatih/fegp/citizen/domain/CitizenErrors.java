package com.fatih.fegp.citizen.domain;

import com.fatih.fegp.common.error.domain.BusinessRuleException;
import com.fatih.fegp.common.error.domain.ResourceNotFoundException;

import java.time.Instant;

public final class CitizenErrors {
    public static final String CITIZEN_INVALID_CITIZEN_ID = "CITIZEN_INVALID_CITIZEN_ID";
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

    public static ResourceNotFoundException notFound(String citizenId) {
        return new ResourceNotFoundException(CITIZEN_NOT_FOUND, "Citizen with citizenId %s is not found.".formatted(citizenId));
    }

    public static BusinessRuleException alreadyExists(String citizenId) {
        return new BusinessRuleException(CITIZEN_ALREADY_EXISTS, "Citizen with citizenId %s already exists.".formatted(citizenId));
    }

    public static BusinessRuleException inactive(String citizenId) {
        return new BusinessRuleException(CITIZEN_INACTIVE, "Citizen with citizenId %s is inactive.".formatted(citizenId));
    }

    public static BusinessRuleException active(String citizenId) {
        return new BusinessRuleException(CITIZEN_ACTIVE, "Citizen with citizenId %s is active.".formatted(citizenId));
    }

    public static BusinessRuleException invalidStatus() {
        return new BusinessRuleException(CITIZEN_INVALID_STATUS, "Invalid citizen status.");
    }

    public static BusinessRuleException invalidCitizenId(String citizenId) {
        return new BusinessRuleException(CITIZEN_INVALID_CITIZEN_ID, "Invalid citizen id %s.".formatted(citizenId));
    }

    public static BusinessRuleException blankFirstName() {
        return new BusinessRuleException(CITIZEN_BLANK_FIRST_NAME, "First name is empty.");
    }

    public static BusinessRuleException blankLastName() {
        return new BusinessRuleException(CITIZEN_BLANK_LAST_NAME, "Last name is empty.");
    }

    public static BusinessRuleException emptyBirthdate() {
        return new BusinessRuleException(CITIZEN_EMPTY_BIRTHDAY, "Birthdate is empty.");
    }

    public static BusinessRuleException tooOldBirthdate(Instant birthDate) {
        return new BusinessRuleException(CITIZEN_TOO_OLD, "Birthdate %s is too old.".formatted(birthDate.toString()));
    }

    public static BusinessRuleException futureBirthdate(Instant birthDate) {
        return new BusinessRuleException(CITIZEN_FUTURE_BIRTHDAY, "Birthdate %s cannot be in the future.".formatted(birthDate));
    }
}
