package com.devconnect.DevConnect.repository;
import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface DeveloperRepository extends JpaRepository<Developer,Long> {
 Optional<Developer> findByEmail(String email);
 boolean existsByEmail(String email);
 boolean existsByPhoneNumber(String phoneNumber);
 boolean existsByEmailAndIdNot(String email,Long id);
 boolean existsByPhoneNumberAndIdNot(String phoneNumber,Long id);
 @Query("select distinct d from Developer d join d.skills s where lower(s.name)=lower(:skill)")
 List<Developer> findBySkillIgnoreCase(@Param("skill") String skill);
}