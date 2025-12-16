package com.statov.agile.repository;

import com.statov.agile.entity.SprintEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SprintRepository extends CrudRepository<SprintEntity, Integer> {

}
