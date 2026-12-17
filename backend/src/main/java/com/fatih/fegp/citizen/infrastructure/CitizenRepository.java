package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CitizenRepository extends JpaRepository<Citizen, String> {
    @Query("""
            select c from Citizen c
            where locate(:term, c.id) > 0
               or locate(lower(:term), lower(concat(c.firstName, ' ', c.lastName))) > 0
            """)
    Page<Citizen> search(@Param("term") String term, Pageable pageable);
}
