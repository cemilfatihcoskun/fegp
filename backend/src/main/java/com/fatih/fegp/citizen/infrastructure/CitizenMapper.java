package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import org.springframework.stereotype.Component;

@Component
public class CitizenMapper {
    public Citizen toDomain(CitizenEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Citizen(
                entity.getCitizenId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getBirthDate(),
                entity.getStatus()
        );
    }

    public CitizenEntity toEntity(Citizen domain) {
        if (domain == null) {
            return null;
        }

        return new CitizenEntity(
                domain.getCitizenId(),
                domain.getFirstName(),
                domain.getLastName(),
                domain.getBirthDate(),
                domain.getStatus()
        );
    }

    public void updateEntity(Citizen domain, CitizenEntity entity) {
        if (domain == null || entity == null) {
            return;
        }

        entity.setFirstName(domain.getFirstName());
        entity.setLastName(domain.getLastName());
        entity.setBirthDate(domain.getBirthDate());
        entity.setStatus(domain.getStatus());
    }
}
