package com.fatih.fegp.citizen.application;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenErrors;
import com.fatih.fegp.citizen.domain.CitizenStatus;
import com.fatih.fegp.citizen.infrastructure.CitizenRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CitizenService {
    private final CitizenRepository citizenRepository;

    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }


    public Citizen insert(String id, String firstName, String lastName, LocalDate birthDate, CitizenStatus status) {
        if (id != null && citizenRepository.existsById(id.trim())) {
            throw CitizenErrors.alreadyExists(id);
        }

        Citizen citizen = Citizen.create(id, firstName, lastName, birthDate, status);
        return citizenRepository.save(citizen);
    }


    public Page<Citizen> all(int page, int size) {
        Sort sort = Sort.by("id").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return citizenRepository.findAll(pageable);
    }

    public Page<Citizen> search(String query, int page, int limit) {
        return citizenRepository.search(query, listPage(page, limit));
    }

    private Pageable listPage(int page, int limit) {
        return PageRequest.of(Math.max(0, page), Math.min(Math.max(1, limit), 50), Sort.by("id"));
    }

    public Citizen findByCitizenId(String id) {
        if (id == null) {
            id = "empty";
        }

        String finalCitizenId = id;
        return citizenRepository.findById(id.trim()).orElseThrow(() -> CitizenErrors.notFound(finalCitizenId));
    }


    public Citizen update(String id, String firstName, String lastName, LocalDate birthDate, CitizenStatus status) {
        Citizen citizen = findByCitizenId(id);

        citizen.update(firstName, lastName, birthDate, status);

        return citizenRepository.save(citizen);
    }

    public Citizen update(Citizen citizen2) {
        Citizen citizen = findByCitizenId(citizen2.getId());

        citizen.update(
                citizen2.getFirstName(),
                citizen2.getLastName(),
                citizen2.getBirthDate(),
                citizen2.getStatus()
        );

        return citizenRepository.save(citizen);
    }

    public Citizen delete(String id) {
        Citizen citizen = findByCitizenId(id);
        citizenRepository.delete(citizen);
        return citizen;
    }

    public Citizen suspend(String id) {
        Citizen citizen = findByCitizenId(id);
        citizen.suspend();
        return citizenRepository.save(citizen);
    }

    public Citizen activate(String id) {
        Citizen citizen = findByCitizenId(id);
        citizen.activate();
        return citizenRepository.save(citizen);
    }

    public Citizen markAsDead(String id) {
        Citizen citizen = findByCitizenId(id);
        citizen.markAsDead();
        return citizenRepository.save(citizen);
    }
}

