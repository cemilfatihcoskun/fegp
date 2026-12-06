package com.fatih.fegp.residence.domain;

import java.util.List;

public interface ResidenceRepository {
    Residence insert(Residence residence);
    boolean update(Residence residence);
    Residence removeByResidenceId(long residenceId);
    Residence findByResidenceId(long residenceId);
    List<Residence> all(int page, int limit);
}
