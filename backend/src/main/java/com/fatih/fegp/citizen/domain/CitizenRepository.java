package com.fatih.fegp.citizen.domain;

import java.util.List;

public interface CitizenRepository {
    Citizen insert(Citizen citizen);
    Citizen save(Citizen citizen);
    Citizen findByCitizenId(String citizenId);
    boolean existsByCitizenId(String citizenId);
    Citizen removeByCitizenId(String citizenId);
    List<Citizen> all(int page, int limit);
}
