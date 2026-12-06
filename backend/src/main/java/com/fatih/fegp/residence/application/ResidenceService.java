package com.fatih.fegp.residence.application;

import com.fatih.fegp.residence.domain.Residence;
import com.fatih.fegp.residence.domain.ResidenceErrors;
import com.fatih.fegp.residence.domain.ResidenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResidenceService {
    private final ResidenceRepository residenceRepository;

    public ResidenceService(ResidenceRepository residenceRepository) {
        this.residenceRepository = residenceRepository;
    }

    public Residence findByResidenceId(long residenceId) {
        Residence residence = residenceRepository.findByResidenceId(residenceId);
        if (residence == null) {
            throw new ResidenceErrors.ResidenceNotFound(residenceId);
        }
        residence.requireActive();
        return residence;
    }

    public Residence insert(long residenceId, String city, String district, String neighborhood, boolean active) {
        return residenceRepository.insert(new Residence(residenceId, city, district, neighborhood, active));
    }

    public Residence update(long residenceId, String city, String district, String neighborhood, boolean active) {
        Residence residence = new Residence(residenceId, city, district, neighborhood, active);
        if (!residenceRepository.update(residence)) {
            throw new ResidenceErrors.ResidenceNotFound(residenceId);
        }
        return residence;
    }

    public Residence removeByResidenceId(long residenceId) {
        Residence residence = residenceRepository.removeByResidenceId(residenceId);
        if (residence == null) {
            throw new ResidenceErrors.ResidenceNotFound(residenceId);
        }
        return residence;
    }

    public List<Residence> all(int page, int limit) {
        return residenceRepository.all(Math.max(0, page), Math.max(1, limit));
    }
}
