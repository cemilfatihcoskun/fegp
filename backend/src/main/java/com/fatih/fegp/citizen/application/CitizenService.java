package com.fatih.fegp.citizen.application;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenRepository;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class CitizenService {
    private final CitizenRepository citizenRepository;

    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }

    public List<Citizen> all(int page, int limit) {
        return citizenRepository.all(page, limit);
    }

    public Citizen insert(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        if (citizenRepository.existsByCitizenId(citizenId)) {
            throw new CitizenErrors.CitizenAlreadyExists(citizenId);
        }
        Citizen citizen = new Citizen(citizenId, firstName, lastName, birthDate, status);
        return citizenRepository.insert(citizen);
    }

    public Citizen save(Citizen citizen) {
        String citizenId = citizen.getCitizenId();
        if (citizenRepository.existsByCitizenId(citizenId)) {
            throw new CitizenErrors.CitizenAlreadyExists(citizenId);
        }
        return citizenRepository.save(citizen);
    }

    public Citizen save(String citizenId, String firstName, String lastName, Instant birthDate, CitizenStatus status) {
        if (citizenRepository.existsByCitizenId(citizenId)) {
            throw new CitizenErrors.CitizenAlreadyExists(citizenId);
        }
        Citizen citizen = new Citizen(citizenId, firstName, lastName, birthDate, status);
        return citizenRepository.save(citizen);
    }

    public Citizen findByCitizenId(String citizenId) {
        Citizen citizen = citizenRepository.findByCitizenId(citizenId);
        if (citizen == null) {
            throw new CitizenErrors.CitizenNotFound(citizenId);
        }
        return citizen;
    }

    public Citizen removeByCitizenId(String citizenId) {
        if (!citizenRepository.existsByCitizenId(citizenId)) {
            throw new CitizenErrors.CitizenNotFound(citizenId);
        }
        return citizenRepository.removeByCitizenId(citizenId);
    }

    public Citizen suspend(String citizenId) {
        Citizen citizen = citizenRepository.findByCitizenId(citizenId);
        if (citizen == null) {
            throw new CitizenErrors.CitizenNotFound(citizenId);
        }
        citizen.setStatus(CitizenStatus.SUSPENDED);
        return citizenRepository.save(citizen);
    }

    public Citizen activate(String citizenId) {
        Citizen citizen = citizenRepository.findByCitizenId(citizenId);
        if (citizen == null) {
            throw new CitizenErrors.CitizenNotFound(citizenId);
        }
        citizen.setStatus(CitizenStatus.ACTIVE);
        return citizenRepository.save(citizen);
    }
}

