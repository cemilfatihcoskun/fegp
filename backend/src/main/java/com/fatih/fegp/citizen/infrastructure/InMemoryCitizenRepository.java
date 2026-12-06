package com.fatih.fegp.citizen.infrastructure;

import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.citizen.domain.CitizenRepository;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

//@Repository
public class InMemoryCitizenRepository implements CitizenRepository {
    private final Map<String, Citizen> citizens = new ConcurrentHashMap<String, Citizen>();

    @Override
    public Citizen insert(Citizen citizen) {
        if (citizen == null) {
            return null;
        }
        citizens.put(citizen.getCitizenId(), citizen);
        return citizen;
    }

    @Override
    public Citizen save(Citizen citizen) {
        if (citizen == null) {
            return null;
        }
        citizens.put(citizen.getCitizenId(), citizen);
        return citizen;
    }

    @Override
    public Citizen findByCitizenId(String citizenId) {
        return citizens.get(citizenId);
    }

    @Override
    public boolean existsByCitizenId(String citizenId) {
        return citizens.containsKey(citizenId);
    }

    @Override
    public Citizen removeByCitizenId(String citizenId) {
        Citizen citizen = citizens.get(citizenId);
        citizens.remove(citizenId);
        return citizen;
    }

    @Override
    public List<Citizen> all(int page, int limit) {
        return new LinkedList<Citizen>(citizens.values());
    }
}
