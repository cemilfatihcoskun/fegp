package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaCitizenRepository implements CitizenRepository {
    private final SpringDataCitizenRepository jpaRepository;
    private final CitizenMapper mapper;

    public JpaCitizenRepository(SpringDataCitizenRepository jpaRepository, CitizenMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Citizen insert(Citizen citizen) {
        if (citizen == null) {
            return null;
        }
        CitizenEntity entity = jpaRepository.save(mapper.toEntity(citizen));
        return mapper.toDomain(entity);
    }

    @Override
    public Citizen save(Citizen citizen) {
        if (citizen == null) {
            return null;
        }
        Optional<CitizenEntity> existing = jpaRepository.findById(citizen.getCitizenId());
        if (existing.isPresent()) {
            CitizenEntity entity = existing.get();
            mapper.updateEntity(citizen, entity);
            return mapper.toDomain(jpaRepository.save(entity));
        }
        CitizenEntity saved = jpaRepository.save(mapper.toEntity(citizen));
        return mapper.toDomain(saved);
    }

    @Override
    public Citizen findByCitizenId(String citizenId) {
        Optional<CitizenEntity> existing = jpaRepository.findById(citizenId);
        if (existing.isEmpty()) {
            return null;
        }
        return mapper.toDomain(existing.get());
    }

    @Override
    public boolean existsByCitizenId(String citizenId) {
        return jpaRepository.existsById(citizenId);
    }

    @Override
    public Citizen removeByCitizenId(String citizenId) {
        Optional<CitizenEntity> existing = jpaRepository.findById(citizenId);
        if (existing.isEmpty()) {
            return null;
        }
        CitizenEntity entity = existing.get();
        Citizen removed = mapper.toDomain(entity);
        jpaRepository.delete(entity);
        return removed;
    }

    @Override
    public List<Citizen> all(int page, int limit) {
        int safePage = Math.max(0, page);
        int safeLimit = Math.max(1, limit);
        Page<CitizenEntity> result = jpaRepository.findAll(PageRequest.of(safePage, safeLimit));
        List<Citizen> citizens = new ArrayList<Citizen>();
        for (CitizenEntity entity : result.getContent()) {
            citizens.add(mapper.toDomain(entity));
        }
        return citizens;
    }
}
