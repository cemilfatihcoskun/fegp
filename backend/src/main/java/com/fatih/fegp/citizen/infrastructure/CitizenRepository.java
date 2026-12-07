package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface CitizenRepository extends JpaRepository<Citizen, String> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Citizen> findWithLockByCitizenId(String citizenId);
    
}
