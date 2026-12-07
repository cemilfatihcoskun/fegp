package com.fatih.fegp.residence.domain;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;

@Table(name = "citizen_residences")
@Entity
public class CitizenResidence {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "citizen_residence_gen")
    @SequenceGenerator(
            name = "citizen_residence_gen",
            sequenceName = "citizen_residence_seq",
            allocationSize = 50
    )
    private Long id;

    @Column(name = "citizen_id", nullable = false, length = 11)
    private String citizenId;

    @Column(name = "address_id", nullable = false, length = 10)
    private String addressId;

    @Enumerated(EnumType.STRING)
    @Column(name = "residence_type", nullable = false)
    private ResidenceType residenceType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CitizenResidenceStatus status;

    @Column(name = "reviewed_by_officer_id")
    private String reviewedByOfficerId;

    @Column(name = "rejection_reason")
    private String rejectionReason;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "reviewed_at")
    private Instant reviewedAt;

    protected CitizenResidence() {}

    private CitizenResidence(Long id,
                             String citizenId,
                             String addressId,
                             ResidenceType residenceType,
                             CitizenResidenceStatus status,
                             String reviewedByOfficerId,
                             String rejectionReason,
                             Instant createdAt,
                             Instant reviewedAt) {


        if (citizenId == null || citizenId.isBlank()) {
            throw CitizenResidenceErrors.emptyCitizenId();
        }

        if (addressId == null || addressId.isBlank()) {
            throw CitizenResidenceErrors.emptyAddressId();
        }

        if (residenceType == null) {
            throw CitizenResidenceErrors.emptyResidenceType();
        }

        if (status == null) {
            throw CitizenResidenceErrors.emptyStatus();
        }

        if (createdAt == null) {
            throw CitizenResidenceErrors.emptyCreatedAt();
        }

        this.id = id;
        this.citizenId = citizenId;
        this.addressId = addressId;
        this.residenceType = residenceType;
        this.status = status;
        this.reviewedByOfficerId = reviewedByOfficerId;
        this.rejectionReason = rejectionReason;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
    }

    public static CitizenResidence create(String citizenId,
                                          String addressId,
                                          ResidenceType residenceType,
                                          CitizenResidenceStatus status,
                                          String reviewedByOfficerId,
                                          String rejectionReason,
                                          Instant createdAt,
                                          Instant reviewedAt) {
        return new CitizenResidence(
                null,
                citizenId,
                addressId,
                residenceType,
                status,
                reviewedByOfficerId,
                rejectionReason,
                createdAt,
                reviewedAt
        );
    }

    public Long getId() {
        return id;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getAddressId() {
        return addressId;
    }

    public ResidenceType getResidenceType() {
        return residenceType;
    }

    public CitizenResidenceStatus getStatus() {
        return status;
    }

    public String getReviewedByOfficerId() {
        return reviewedByOfficerId;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getReviewedAt() {
        return reviewedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof CitizenResidence other)) {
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
