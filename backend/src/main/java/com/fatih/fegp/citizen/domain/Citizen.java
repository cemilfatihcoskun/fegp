package com.fatih.fegp.citizen.domain;

import com.fatih.fegp.common.error.DomainGuard;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Objects;

@Entity
@Table(name = "citizens")
public class Citizen {
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private String id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CitizenStatus status;

    // To silence JPA
    protected Citizen() {
    }

    private Citizen(String id,
                    String firstName,
                    String lastName,
                    LocalDate birthDate,
                    CitizenStatus status) {
        if (!validateId(id)) {
            throw CitizenErrors.invalidId(id);
        }
        this.id = id.trim();
        update(firstName, lastName, birthDate, status);
    }

    public static Citizen create(String id, String firstName, String lastName, LocalDate birthDate, CitizenStatus status) {
        return new Citizen(id, firstName, lastName, birthDate, status);
    }

    public void update(String firstName,
                  String lastName,
                  LocalDate birthDate,
                  CitizenStatus status) {
        // TODO: Check whether using utc is problematic or not
        ZoneId zoneId = ZoneId.of("+00:00");
        Instant today = LocalDate.now(ZoneOffset.UTC).atStartOfDay(zoneId).toInstant();
        Instant minBirthDate = LocalDate.of(1870, 1, 1).atStartOfDay(zoneId).toInstant();
        Instant birthDate2 = birthDate.atStartOfDay(zoneId).toInstant();

        DomainGuard.requireNonBlank(firstName, CitizenErrors::blankFirstName);
        DomainGuard.requireNonBlank(lastName, CitizenErrors::blankLastName);
        DomainGuard.requireNonNull(birthDate, CitizenErrors::emptyBirthdate);
        DomainGuard.requireNotBefore(birthDate2, minBirthDate, CitizenErrors::tooOldBirthdate);
        DomainGuard.requireNotAfter(birthDate2, today, CitizenErrors::futureBirthdate);
        DomainGuard.requireNonNull(status, CitizenErrors::invalidStatus);

        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.birthDate = birthDate;
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Citizen other)) {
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


    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public CitizenStatus getStatus() {
        return status;
    }

    public boolean isActive() {
        return status == CitizenStatus.ACTIVE;
    }

    public void suspend() {
        this.status = CitizenStatus.SUSPENDED;
    }

    public void activate() {
        this.status = CitizenStatus.ACTIVE;
    }

    public void markAsDead() {
        this.status = CitizenStatus.DEAD;
    }

    /**
     * Validates TC National ID by using the official checksum algorithm:
     * <p>
     * 10th digit = (7 * sum(1,3,5,7,9) - sum(2,4,6,8)) % 10 11th digit =
     * sum(1,2,3,4,5,6,7,8,9,10) % 10
     * </p>
     *
     * @param id is 11 digit national identity number
     * @return true if the national id is valid
     */
    public static boolean validateId(String id) {
        if (id == null) {
            return false;
        }

        String trimmed = id.trim();
        if (trimmed.length() != 11 || trimmed.charAt(0) == '0') {
            return false;
        }

        for (int i = 0; i < 11; i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                return false;
            }
        }

        // Differentiates the parity and adds accordingly
        long oddSum = 0;
        long evenSum = 0;
        for (int i = 0; i < 9; i++) {
            int digit = trimmed.charAt(i) - '0';
            if (i % 2 == 0) {
                oddSum += digit;
            } else {
                evenSum += digit;
            }
        }

        // Adding 100 for dismissing negative modulo antics
        long d10Comp = (7 * oddSum - evenSum + 100) % 10;
        long d11Comp = (oddSum + evenSum + d10Comp) % 10;

        int d10Act = trimmed.charAt(9) - '0';
        int d11Act = trimmed.charAt(10) - '0';

        return d10Comp == d10Act && d11Comp == d11Act;
    }

}
