package com.fatih.fegp.citizen.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

interface SpringDataCitizenRepository extends JpaRepository<CitizenEntity, String> { }
