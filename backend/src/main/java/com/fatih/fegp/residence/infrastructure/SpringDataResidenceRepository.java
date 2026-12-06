package com.fatih.fegp.residence.infrastructure;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

interface SpringDataResidenceRepository extends JpaRepository<ResidenceEntity, Long> {
    @Modifying
    @Query(value = """
            INSERT INTO residences (residence_id, city, district, neighborhood, active)
            VALUES (:residenceId, :city, :district, :neighborhood, :active)
            ON CONFLICT (residence_id) DO NOTHING
            """, nativeQuery = true)
    int insert(long residenceId, String city, String district, String neighborhood, boolean active);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT residence FROM ResidenceEntity residence WHERE residence.residenceId = :residenceId")
    Optional<ResidenceEntity> findForUpdate(long residenceId);
}
