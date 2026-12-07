package com.fatih.fegp.residence.domain;

import com.fatih.fegp.common.error.domain.BusinessRuleException;
import com.fatih.fegp.common.error.domain.ResourceNotFoundException;

public class CitizenResidenceErrors {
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

    public static ResourceNotFoundException notFound(Long id) {
        return new ResourceNotFoundException(CITIZEN_RESIDENCE_NOT_FOUND, "Citizen residence with id %s is not found.".formatted(id));
    }

    public static BusinessRuleException alreadyExists(Long id) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_ALREADY_EXISTS, "Citizen residence with id %s already exists.".formatted(id));
    }

    public static BusinessRuleException invalidId(Long id) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_INVALID_ID, "Invalid citizen residence id %s.".formatted(id));
    }

    public static BusinessRuleException emptyCitizenId() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_CITIZEN_ID, "Citizen id is empty.");
    }

    public static BusinessRuleException undefinedCitizenId(String citizenId) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_CITIZEN_ID, "Citizen id %s is undefined.".formatted(citizenId));
    }

    public static BusinessRuleException emptyAddressId() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_ADDRESS_ID, "Address id is empty.");
    }

    public static BusinessRuleException undefinedAddressId(String addressId) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_ADDRESS_ID, "Address id %s is undefined.".formatted(addressId));
    }

    public static BusinessRuleException emptyResidenceType() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_RESIDENCE_TYPE, "Residence type is empty.");
    }

    public static BusinessRuleException emptyStatus() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_STATUS, "Status is empty.");
    }

    public static BusinessRuleException emptyReviewedByOfficerId() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_REVIEWED_BY_OFFICER_ID, "Reviewing officer id is empty.");
    }

    public static BusinessRuleException undefinedReviewedByOfficerId(String reviewedByOfficerId) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_BY_OFFICER_ID, "Reviewing officer id %s is undefined.".formatted(reviewedByOfficerId));
    }

    public static BusinessRuleException emptyRejectionReason() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_REJECTION_REASON, "Rejection reason is empty.");
    }

    public static BusinessRuleException undefinedRejectionReason(String rejectionReason) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_REJECTION_REASON, "Rejection reason %s is undefined.".formatted(rejectionReason));
    }

    public static BusinessRuleException emptyCreatedAt() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_CREATED_AT, "Creation timestamp is empty.");
    }

    public static BusinessRuleException undefinedCreatedAt(String createdAt) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_CREATED_AT, "Creation timestamp %s is undefined.".formatted(createdAt));
    }

    public static BusinessRuleException emptyReviewedAt() {
        return new BusinessRuleException(CITIZEN_RESIDENCE_EMPTY_REVIEWED_AT, "Review timestamp is empty.");
    }

    public static BusinessRuleException undefinedReviewedAt(String reviewedAt) {
        return new BusinessRuleException(CITIZEN_RESIDENCE_UNDEFINED_REVIEWED_AT, "Review timestamp %s is undefined.".formatted(reviewedAt));
    }
}
