package com.educationonline.backend.repositories;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.educationonline.backend.entities.teachers;

@Repository
public interface teachersRepository extends JpaRepository<teachers, Long> {

    teachers findByUserTID(Long userId);
}
