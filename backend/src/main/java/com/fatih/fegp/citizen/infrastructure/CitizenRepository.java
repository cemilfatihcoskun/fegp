package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitizenRepository extends JpaRepository<Citizen, String> {

}
