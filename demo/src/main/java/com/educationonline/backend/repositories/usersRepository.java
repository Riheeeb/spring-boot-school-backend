package com.educationonline.backend.repositories;



import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.educationonline.backend.entities.users;




@Repository
public interface usersRepository extends JpaRepository <User, Long> {
 
   users findByEmail(String email);
    boolean existsByEmail(String email);
    


}
