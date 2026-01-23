package com.educationonline.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.educationonline.backend.entities.stream;

@Repository
public interface streamRepository extends JpaRepository<stream, Long> {

    Optional<stream> findByNamestream(String namestream);
}
