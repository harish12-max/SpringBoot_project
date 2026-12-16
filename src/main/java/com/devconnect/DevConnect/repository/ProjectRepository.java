package com.devconnect.DevConnect.repository;
import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ProjectRepository extends JpaRepository<Project,Long> {
 @Query("select distinct p from Project p left join p.techStack t left join p.skills s where lower(t.name)=lower(:skill) or lower(s)=lower(:skill)")
 List<Project> findBySkillIgnoreCase(@Param("skill") String skill);
 @Query("select distinct p from Project p left join p.members m where p.projectOwner.id=:developerId or m.developer.id=:developerId")
 List<Project> findByDeveloperId(@Param("developerId") Long developerId);
}