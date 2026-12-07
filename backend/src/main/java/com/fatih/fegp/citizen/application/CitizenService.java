package com.fatih.fegp.citizen.application;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import com.fatih.fegp.citizen.infrastructure.CitizenRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class CitizenService {
    private final CitizenRepository citizenRepository;

    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }


    public Citizen insert(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        if (citizenId != null && citizenRepository.existsById(citizenId.trim())) {
            throw CitizenErrors.alreadyExists(citizenId);
        }

        Citizen citizen = Citizen.create(citizenId, firstName, lastName, birthDate, status);
        return citizenRepository.save(citizen);
    }


    // TODO: Check the page and limit conditions what will be happen if they would give 1M etc.
    public Page<Citizen> all(int page, int limit) {
        int safePage = Math.max(0, page);
        int safeLimit = Math.max(1, limit);
        Pageable pageable = PageRequest.of(safePage, safeLimit);
        return citizenRepository.findAll(pageable);
    }

    public Citizen findByCitizenId(String citizenId) {
        if (citizenId == null) {
            citizenId = "empty";
        }

        String finalCitizenId = citizenId;
        return citizenRepository.findById(citizenId.trim()).orElseThrow(() -> CitizenErrors.notFound(finalCitizenId));
    }


    public Citizen update(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        Citizen citizen = findByCitizenId(citizenId);

        citizen.setFirstName(firstName);
        citizen.setLastName(lastName);
        citizen.setBirthDate(birthDate);
        if (status == CitizenStatus.ACTIVE) {
            citizen.activate();
        }
        else if (status == CitizenStatus.SUSPENDED) {
            citizen.suspend();
        }

        return citizenRepository.save(citizen);
    }

    public Citizen update(Citizen citizen2) {
        Citizen citizen = findByCitizenId(citizen2.getCitizenId());

        citizen.setFirstName(citizen2.getFirstName());
        citizen.setLastName(citizen2.getLastName());
        citizen.setBirthDate(citizen2.getBirthDate());
        if (citizen2.getStatus() == CitizenStatus.ACTIVE) {
            citizen.activate();
        }
        else if (citizen2.getStatus() == CitizenStatus.SUSPENDED) {
            citizen.suspend();
        }

        return citizenRepository.save(citizen);
    }

    public Citizen delete(String citizenId) {
        Citizen citizen = findByCitizenId(citizenId);
        citizenRepository.delete(citizen);
        return citizen;
    }

    public Citizen suspend(String citizenId) {
        Citizen citizen = findByCitizenId(citizenId);
        citizen.suspend();
        return citizenRepository.save(citizen);
    }

    public Citizen activate(String citizenId) {
        Citizen citizen = findByCitizenId(citizenId);
        citizen.activate();
        return citizenRepository.save(citizen);
    }
}

