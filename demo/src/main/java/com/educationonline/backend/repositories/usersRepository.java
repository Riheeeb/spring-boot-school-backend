package com.educationonline.backend.repositories;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.educationonline.backend.entities.users;




@Repository
public interface usersRepository extends JpaRepository <users, Long> {

   users findByEmail(String email);
    boolean existsByEmail(String email);



}
