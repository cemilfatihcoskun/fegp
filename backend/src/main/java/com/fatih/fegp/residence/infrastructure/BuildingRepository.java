package com.fatih.fegp.residence.infrastructure;

import com.fatih.fegp.residence.domain.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuildingRepository extends JpaRepository<Building, String> {
    @Query("""
            select b from Building b
            where locate(lower(:term), lower(b.id)) > 0
               or locate(lower(:term), lower(b.name)) > 0
               or locate(lower(:term), lower(b.city)) > 0
               or locate(lower(:term), lower(b.district)) > 0
               or locate(lower(:term), lower(b.neighborhood)) > 0
               or locate(lower(:term), lower(b.street)) > 0
               or locate(lower(:term), lower(b.exteriorDoor)) > 0
            """)
    Page<Building> search(@Param("term") String term, Pageable pageable);
}
