package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeveloperRepository extends JpaRepository<Developer,Long> {

    Optional<Developer> findByEmail(String email);

    Optional<Developer>findByPhoneNumber(String phoneNumber);

    public boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);

//    public List<Developer> getDeveloperBySkill(String skill);

    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s WHERE LOWER(s.name)= LOWER(:skillName)")
    public List<Developer> getDeveloperBySkill(@Param("skillName") String skill);

    @Query(value="SELECT COUNT(*) FROM developers  WHERE email = :email AND " +
                  "phone_number = :phoneNumber",nativeQuery=true)
    Optional<Developer>  findByEmailAndPhoneNumber(String email,String phoneNumber);


}
