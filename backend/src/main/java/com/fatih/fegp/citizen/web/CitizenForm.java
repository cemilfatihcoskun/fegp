package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.domain.CitizenStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class CitizenForm {
    private String id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;

    @NotNull
    private CitizenStatus status = CitizenStatus.ACTIVE;

    public static CitizenForm from(CitizenResponseDto citizen) {
        CitizenForm form = new CitizenForm();
        form.setId(citizen.id());
        form.setFirstName(citizen.firstName());
        form.setLastName(citizen.lastName());
        form.setBirthDate(citizen.birthDate());
        form.setStatus(citizen.status());
        return form;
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
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public CitizenStatus getStatus() {
        return status;
    }

    public void setStatus(CitizenStatus status) {
        this.status = status;
    }
}
