package com.statov.agile.repository;

import com.statov.agile.entity.ReleaseStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReleaseStatusRepository extends JpaRepository<ReleaseStatusEntity, Integer> {

    Optional<ReleaseStatusEntity> findByName(String name);

}
