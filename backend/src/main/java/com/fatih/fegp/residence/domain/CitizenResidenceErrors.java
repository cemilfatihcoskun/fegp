package com.fatih.fegp.residence.domain;

import com.fatih.fegp.common.error.domain.DomainException;

public class CitizenResidenceErrors {
    public static final String CITIZEN_RESIDENCE_INVALID_FIELD = "CITIZEN_RESIDENCE_INVALID_FIELD";
    public static final String CITIZEN_RESIDENCE_INVALID_ID = "CITIZEN_RESIDENCE_INVALID_ID";
    public static final String CITIZEN_RESIDENCE_NOT_FOUND = "CITIZEN_RESIDENCE_NOT_FOUND";
    public static final String CITIZEN_RESIDENCE_ALREADY_EXISTS = "CITIZEN_RESIDENCE_ALREADY_EXISTS";
    public static final String CITIZEN_RESIDENCE_EMPTY_CITIZEN_ID = "CITIZEN_RESIDENCE_EMPTY_CITIZEN_ID";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_CITIZEN_ID = "CITIZEN_RESIDENCE_UNDEFINED_CITIZEN_ID";
    public static final String CITIZEN_RESIDENCE_EMPTY_ADDRESS_ID = "CITIZEN_RESIDENCE_EMPTY_ADDRESS_ID";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_ADDRESS_ID = "CITIZEN_RESIDENCE_UNDEFINED_ADDRESS_ID";
    public static final String CITIZEN_RESIDENCE_EMPTY_RESIDENCE_TYPE = "CITIZEN_RESIDENCE_EMPTY_RESIDENCE_TYPE";
    public static final String CITIZEN_RESIDENCE_EMPTY_STATUS = "CITIZEN_RESIDENCE_EMPTY_STATUS";
    public static final String CITIZEN_RESIDENCE_EMPTY_REVIEWED_BY_OFFICER_ID = "CITIZEN_RESIDENCE_EMPTY_REVIEWED_BY_OFFICER_ID";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_BY_OFFICER_ID = "CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_BY_OFFICER_ID";
    public static final String CITIZEN_RESIDENCE_EMPTY_REJECTION_REASON = "CITIZEN_RESIDENCE_EMPTY_REJECTION_REASON";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_REJECTION_REASON = "CITIZEN_RESIDENCE_UNDEFINED_REJECTION_REASON";
    public static final String CITIZEN_RESIDENCE_EMPTY_CREATED_AT = "CITIZEN_RESIDENCE_EMPTY_CREATED_AT";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_CREATED_AT = "CITIZEN_RESIDENCE_UNDEFINED_CREATED_AT";
    public static final String CITIZEN_RESIDENCE_EMPTY_REVIEWED_AT = "CITIZEN_RESIDENCE_EMPTY_REVIEWED_AT";
    public static final String CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_AT = "CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_AT";

    private CitizenResidenceErrors() {
    }

    public static DomainException invalidField(String field) {
        return new DomainException(CITIZEN_RESIDENCE_INVALID_FIELD, "Invalid citizen residence field: %s.".formatted(field));
    }

    public static DomainException notFound(Long id) {
        return new DomainException(CITIZEN_RESIDENCE_NOT_FOUND, "Citizen residence with id %s is not found.".formatted(id));
    }

    public static DomainException alreadyExists(Long id) {
        return new DomainException(CITIZEN_RESIDENCE_ALREADY_EXISTS, "Citizen residence with id %s already exists.".formatted(id));
    }

    public static DomainException invalidId(Long id) {
        return new DomainException(CITIZEN_RESIDENCE_INVALID_ID, "Invalid citizen residence id %s.".formatted(id));
    }

    public static DomainException emptyCitizenId() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_CITIZEN_ID, "Citizen id is empty.");
    }

    public static DomainException undefinedCitizenId(String citizenId) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_CITIZEN_ID, "Citizen id %s is undefined.".formatted(citizenId));
    }

    public static DomainException emptyAddressId() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_ADDRESS_ID, "Address id is empty.");
    }

    public static DomainException undefinedAddressId(String addressId) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_ADDRESS_ID, "Address id %s is undefined.".formatted(addressId));
    }

    public static DomainException emptyResidenceType() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_RESIDENCE_TYPE, "Residence type is empty.");
    }

    public static DomainException emptyStatus() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_STATUS, "Status is empty.");
    }

    public static DomainException emptyReviewedByOfficerId() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_REVIEWED_BY_OFFICER_ID, "Reviewing officer id is empty.");
    }

    public static DomainException undefinedReviewedByOfficerId(String reviewedByOfficerId) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_BY_OFFICER_ID, "Reviewing officer id %s is undefined.".formatted(reviewedByOfficerId));
    }

    public static DomainException emptyRejectionReason() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_REJECTION_REASON, "Rejection reason is empty.");
    }

    public static DomainException undefinedRejectionReason(String rejectionReason) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_REJECTION_REASON, "Rejection reason %s is undefined.".formatted(rejectionReason));
    }

    public static DomainException emptyCreatedAt() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_CREATED_AT, "Creation timestamp is empty.");
    }

    public static DomainException undefinedCreatedAt(String createdAt) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_CREATED_AT, "Creation timestamp %s is undefined.".formatted(createdAt));
    }

    public static DomainException emptyReviewedAt() {
        return new DomainException(CITIZEN_RESIDENCE_EMPTY_REVIEWED_AT, "Review timestamp is empty.");
    }

    public static DomainException undefinedReviewedAt(String reviewedAt) {
        return new DomainException(CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_AT, "Review timestamp %s is undefined.".formatted(reviewedAt));
    }
}
