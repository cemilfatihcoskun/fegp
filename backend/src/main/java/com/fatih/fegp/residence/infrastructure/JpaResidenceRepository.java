package com.fatih.fegp.residence.infrastructure;

import com.fatih.fegp.residence.domain.Residence;
import com.fatih.fegp.residence.domain.ResidenceErrors;
import com.fatih.fegp.residence.domain.ResidenceRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class JpaResidenceRepository implements ResidenceRepository {
    private final SpringDataResidenceRepository jpaRepository;

    public JpaResidenceRepository(SpringDataResidenceRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional
    public Residence insert(Residence residence) {
        int inserted = jpaRepository.insert(
                residence.getResidenceId(),
                residence.getCity(),
                residence.getDistrict(),
                residence.getNeighborhood(),
                residence.isActive()
        );
        if (inserted == 0) {
            throw new ResidenceErrors.ResidenceAlreadyExists(residence.getResidenceId());
        }
        return residence;
    }

    @Override
    @Transactional
    public boolean update(Residence residence) {
        ResidenceEntity entity = jpaRepository.findForUpdate(residence.getResidenceId()).orElse(null);
        if (entity == null) {
            return false;
        }
        entity.updateFrom(residence);
        return true;
    }

    @Override
    @Transactional
    public Residence removeByResidenceId(long residenceId) {
        ResidenceEntity entity = jpaRepository.findForUpdate(residenceId).orElse(null);
        if (entity == null) {
            return null;
        }
        Residence removed = entity.toDomain();
        jpaRepository.delete(entity);
        return removed;
    }

    @Override
    public Residence findByResidenceId(long residenceId) {
        return jpaRepository.findById(residenceId).map(ResidenceEntity::toDomain).orElse(null);
    }

    @Override
    public List<Residence> all(int page, int limit) {
        PageRequest pageRequest = PageRequest.of(page, limit, Sort.by("residenceId"));
        return jpaRepository.findAll(pageRequest).map(ResidenceEntity::toDomain).getContent();
    }
}
