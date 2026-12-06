package com.fatih.fegp.citizen.domain;

import java.time.Instant;

public class Citizen {
    private String citizenId;
    private String firstName;
    private String lastName;
    private Instant birthDate;
    private CitizenStatus status;


    private void makeCitizen(String citizenId, String firstName, String lastName, Instant birthDate, String status) {
        try {
            long id = Long.parseLong(citizenId);
            if (!Citizen.validateCitizenId(id)) {
                throw new CitizenErrors.CitizenInvalidCitizenId(citizenId);
            }
        } catch (NumberFormatException exception) {
            throw new CitizenErrors.CitizenInvalidCitizenId(citizenId);
        }
        if (!Citizen.validateName(firstName) || !Citizen.validateName(lastName)) {
            throw new CitizenErrors.CitizenNameBlank();
        }

        if (!Citizen.validateCitizenStatus(status)) {
            throw new CitizenErrors.CitizenInvalidStatus(status);
        }

        this.citizenId = citizenId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.status = CitizenStatus.valueOf(status);
    }


    public Citizen(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        makeCitizen(citizenId, firstName, lastName, birthDate, status == null ? null : status.name());
    }

    public Citizen(String citizenId, String firstName, String lastName, Instant birthDate, String status) {
        makeCitizen(citizenId, firstName, lastName, birthDate, status);
    }

    private Citizen() {
    }

    // For entity to domain object mapping
    // Quick creation without checking for errors
    public static Citizen createCheckless(String citizenId,
                                            String firstName,
                                            String lastName,
                                            Instant birthDate,
                                            CitizenStatus status) {
        Citizen citizen = new Citizen();
        citizen.citizenId = citizenId;
        citizen.firstName = firstName;
        citizen.lastName = lastName;
        citizen.birthDate = birthDate;
        citizen.status = status;
        return citizen;
    }

    public final String getCitizenId() {
        return citizenId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw new CitizenErrors.CitizenNameBlank();
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new CitizenErrors.CitizenNameBlank();
        }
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
        if (status == null) {
            throw new CitizenErrors.CitizenInvalidStatus("");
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

    public static void requireUnregistered(String citizenId, boolean registered) {
        if (registered) {
            throw new CitizenErrors.CitizenAlreadyExists(citizenId);
        }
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
    public static boolean validateCitizenId(long id) {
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

    public boolean validateCitizenId(String citizenId) {
        try {
            if (citizenId == null) {
                return false;
            }
            String trimmed = citizenId.trim();
            if (trimmed.isBlank() || trimmed.length() != 11) {
                return false;
            }
            long id = Long.parseLong(trimmed);
            if (!Citizen.validateCitizenId(id)) {
                throw new CitizenErrors.CitizenInvalidCitizenId(citizenId);
            }
        } catch (NumberFormatException exception) {
            throw new CitizenErrors.CitizenInvalidCitizenId(citizenId);
        }

        return true;
    }

    public static boolean validateName(String name) {
        return name != null && !name.isBlank();
    }

    private static boolean validateCitizenStatus(String status) {
        for (CitizenStatus citizenStatus : CitizenStatus.values()) {
            if (citizenStatus.toString().equals(status)) {
                return true;
            }
        }
        return false;
    }
}
