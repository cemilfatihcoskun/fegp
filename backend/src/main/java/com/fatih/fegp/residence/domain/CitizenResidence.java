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

    @Column(name = "building_id", nullable = false, length = 10)
    private String buildingId;

    @Column(name = "interior_door", length = 10)
    private String interiorDoor;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 16)
    private CitizenResidenceStatus status;

    @Column(name = "reviewed_by_officer_id", nullable = false, length = 11)
    private String reviewedByOfficerId;

    @Column(name = "rejection_reason", length = 255)
    private String rejectionReason;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "reviewed_at")
    private Instant reviewedAt;

    protected CitizenResidence() {}

    private CitizenResidence(String citizenId,
                             String buildingId,
                             String interiorDoor,
                             CitizenResidenceStatus status,
                             String reviewedByOfficerId,
                             String rejectionReason,
                             Instant createdAt,
                             Instant reviewedAt) {


        if (citizenId == null || citizenId.isBlank() || citizenId.length() > 11) {
            throw CitizenResidenceErrors.invalidField("citizenId");
        }

        if (buildingId == null || buildingId.isBlank() || buildingId.length() > 10) {
            throw CitizenResidenceErrors.invalidField("buildingId");
        }

        if (interiorDoor != null && interiorDoor.length() > 10) {
            throw CitizenResidenceErrors.invalidField("interiorDoor");
        }

        if (reviewedByOfficerId == null || reviewedByOfficerId.isBlank() || reviewedByOfficerId.length() > 11) {
            throw CitizenResidenceErrors.invalidField("reviewedByOfficerId");
        }

        if (rejectionReason != null && rejectionReason.length() > 255) {
            throw CitizenResidenceErrors.invalidField("rejectionReason");
        }

        if (status == null) {
            throw CitizenResidenceErrors.emptyStatus();
        }

        if (createdAt == null) {
            throw CitizenResidenceErrors.emptyCreatedAt();
        }

        this.citizenId = citizenId;
        this.buildingId = buildingId;
        this.interiorDoor = interiorDoor;
        this.status = status;
        this.reviewedByOfficerId = reviewedByOfficerId;
        this.rejectionReason = rejectionReason;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
    }

    public static CitizenResidence create(String citizenId,
                                          String buildingId,
                                          String interiorDoor,
                                          CitizenResidenceStatus status,
                                          String reviewedByOfficerId,
                                          String rejectionReason,
                                          Instant createdAt,
                                          Instant reviewedAt) {
        return new CitizenResidence(
                citizenId,
                buildingId,
                interiorDoor,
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

    public String getBuildingId() {
        return buildingId;
    }

    public String getInteriorDoor() {
        return interiorDoor;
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
