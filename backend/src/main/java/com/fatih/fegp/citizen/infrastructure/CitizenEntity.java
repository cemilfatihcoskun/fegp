package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.CitizenStatus;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "citizens")
public class CitizenEntity {
    @Id
    @Column(name = "citizen_id", nullable = false, updatable = false)
    private String citizenId;

    @Column(name = "firstName", nullable = false)
    private String firstName;

    @Column(name = "lastName", nullable = false)
    private String lastName;

    @Column(name = "birthDate", nullable = false)
    private Instant birthDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CitizenStatus status;

    // To silence JPA
    protected CitizenEntity() {

    }

    public CitizenEntity(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        this.citizenId = citizenId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.status = status;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Instant getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Instant birthDate) {
        this.birthDate = birthDate;
    }

    public CitizenStatus getStatus() {
        return status;
    }

    public void setStatus(CitizenStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof CitizenEntity other)) {
            return false;
        }

        if (this.citizenId == null || other.citizenId == null) {
            return false;
        }

        return Objects.equals(this.citizenId, other.citizenId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(citizenId);
    }
}
