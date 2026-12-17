package com.fatih.fegp.residence.application;

import com.fatih.fegp.residence.domain.Building;
import com.fatih.fegp.residence.domain.BuildingErrors;
import com.fatih.fegp.residence.infrastructure.BuildingRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BuildingService {
    private final BuildingRepository repository;

    public BuildingService(BuildingRepository repository) {
        this.repository = repository;
    }

    public Page<BuildingData> all(int page, int limit) {
        return repository.findAll(PageRequest.of(page, limit, Sort.by("id"))).map(BuildingData::from);
    }

    public Page<BuildingData> search(String query, int page, int limit) {
        return repository.search(query, PageRequest.of(page, limit, Sort.by("id"))).map(BuildingData::from);
    }

    public BuildingData find(String id) {
        return BuildingData.from(requireBuilding(id));
    }

    public BuildingData create(BuildingData data) {
        Building building = Building.create(data.id(), data.name(), data.category(), data.city(), data.district(),
                data.neighborhood(), data.street(), data.exteriorDoor(), data.latitude(), data.longitude());
        if (repository.existsById(building.getId())) {
            throw BuildingErrors.alreadyExists();
        }
        try {
            return BuildingData.from(repository.saveAndFlush(building));
        } catch (DataIntegrityViolationException exception) {
            if (repository.existsById(building.getId())) {
                throw BuildingErrors.alreadyExists();
            }
            throw exception;
        }
    }

    @Transactional
    public void update(String id, BuildingData data) {
        Building building = requireBuilding(id);
        building.update(data.name(), data.category(), data.city(), data.district(), data.neighborhood(),
                data.street(), data.exteriorDoor(), data.latitude(), data.longitude());
    }

    @Transactional
    public void delete(String id) {
        repository.delete(requireBuilding(id));
        try {
            repository.flush();
        } catch (DataIntegrityViolationException exception) {
            throw BuildingErrors.inUse();
        }
    }

    private Building requireBuilding(String id) {
        return repository.findById(id).orElseThrow(BuildingErrors::notFound);
    }
}
