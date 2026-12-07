package com.fatih.fegp.citizen.domain;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
    private Instant birthDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CitizenStatus status;

    // To silence JPA
    protected Citizen() {

    }

    private Citizen(String id, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        if (!validateId(id)) {
            throw CitizenErrors.invalidId(id);
        }
        this.id = id.trim();

        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setBirthDate(birthDate);
        this.setStatus(status);
    }

    public static Citizen create(String id, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        return new Citizen(id, firstName, lastName, birthDate, status);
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

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (!validateName(firstName)) {
            throw CitizenErrors.blankFirstName();
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (!validateName(lastName)) {
            throw CitizenErrors.blankLastName();
        }
        this.lastName = lastName.trim();
    }

    public Instant getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Instant birthDate) {
        if (birthDate == null) {
            throw CitizenErrors.emptyBirthdate();
        }
        else {
            if (birthDate.isAfter(Instant.now())) {
                throw CitizenErrors.futureBirthdate(birthDate);
            }

            Instant oneFiftyYearsBeforeNow = ZonedDateTime.now(ZoneOffset.UTC).minusYears(150).toInstant();
            if (birthDate.isBefore(oneFiftyYearsBeforeNow)) {
                throw CitizenErrors.tooOldBirthdate(birthDate);
            }
        }
        this.birthDate = birthDate;
    }

    public CitizenStatus getStatus() {
        return status;
    }

    private void setStatus(CitizenStatus status) {
        if (status == null) {
            throw CitizenErrors.invalidStatus();
        }
        this.status = status;
    }

    public boolean isActive() {
        return status == CitizenStatus.ACTIVE;
    }

    public void suspend() {
        setStatus(CitizenStatus.SUSPENDED);
    }

    public void activate() {
        setStatus(CitizenStatus.ACTIVE);
    }

    /**
     * Validates TC National ID by using the official checksum algorithm:
     * <p>
     * 10th digit = (7 * sum(1,3,5,7,9) - sum(2,4,6,8)) % 10 11th digit =
     * sum(1,2,3,4,5,6,7,8,9,10) % 10
     * </p>
     *
     * @param id is a 11 digit national identity number
     * @return true if the national id is valid
     */
    public static boolean validateId(long id) {
        if (id < 10_000_000_000L || id > 99_999_999_999L) {
            return false;
        }

        // Starts from the 9th digit
        // Divides the id by 10 in each step
        long oddDigitsSum = 0;
        long evenDigitsSum = 0;
        for (long n = id / 100; n > 0; n /= 10) {
            oddDigitsSum += n % 10;
            n /= 10;
            evenDigitsSum += n % 10;
        }

        // Adding 100 for dismissing negative modulo antics
        long tenthDigitCalculated = (7 * oddDigitsSum - evenDigitsSum + 100) % 10;
        long eleventhDigitCalculated = (oddDigitsSum + evenDigitsSum + tenthDigitCalculated) % 10;

        long tenthDigitActual = (id / 10) % 10;
        long eleventhDigitActual = id % 10;

        return tenthDigitCalculated == tenthDigitActual && eleventhDigitCalculated == eleventhDigitActual;
    }

    public static boolean validateId(String id) {
        if (id == null) {
            return false;
        }
        String trimmed = id.trim();
        if (trimmed.length() != 11) {
            return false;
        }
        try {
            long lid = Long.parseLong(trimmed);
            return validateId(lid);
        } catch (NumberFormatException exception) {
            return false;
        }
    }

    public static boolean validateName(String name) {
        return name != null && !name.isBlank();
    }
}
