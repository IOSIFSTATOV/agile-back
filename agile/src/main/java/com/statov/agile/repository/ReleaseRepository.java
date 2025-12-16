package com.statov.agile.repository;

import com.statov.agile.entity.ReleaseEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReleaseRepository extends CrudRepository<ReleaseEntity, Integer> {

    boolean existsByVersion(String version);

}
