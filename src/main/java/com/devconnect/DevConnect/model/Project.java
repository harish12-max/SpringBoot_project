package com.devconnect.DevConnect.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="projects")
public class Project {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long projectId;
 @Column(name="project_title",nullable=false) private String projectTitle;
 @Column(name="project_description",nullable=false) private String projectDescription;
 @ElementCollection(fetch=FetchType.LAZY)
 @CollectionTable(name="project_skills",joinColumns=@JoinColumn(name="project_id"))
 @Column(name="skill") private List<String> skills=new ArrayList<>();
 // Group C's entity model stores the project owner relationship as a Developer ID.
 @Column(name="project_owner_id",nullable=false) private Long projectOwnerId;
 @Column(name="created_at",updatable=false) private LocalDateTime projectCreatedAt;
 @Column(name="github_url") private String gitHubUrl;
 @ElementCollection(fetch=FetchType.LAZY)
 @CollectionTable(name="project_members",joinColumns=@JoinColumn(name="project_id"))
 @Column(name="member_id") private List<Long> memberIds=new ArrayList<>();
 @PrePersist protected void onCreate(){projectCreatedAt=LocalDateTime.now();}
 public Project(){}
 public Long getProjectId(){return projectId;} public void setProjectId(Long value){projectId=value;}
 public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String value){projectTitle=value;}
 public String getProjectDescription(){return projectDescription;} public void setProjectDescription(String value){projectDescription=value;}
 public List<String> getSkills(){return skills;} public void setSkills(List<String> value){skills=value==null?new ArrayList<>():new ArrayList<>(value);}
 public Long getProjectOwnerId(){return projectOwnerId;} public void setProjectOwnerId(Long value){projectOwnerId=value;}
 public LocalDateTime getProjectCreatedAt(){return projectCreatedAt;} public void setProjectCreatedAt(LocalDateTime value){projectCreatedAt=value;}
 public String getGitHubUrl(){return gitHubUrl;} public void setGitHubUrl(String value){gitHubUrl=value;}
 public List<Long> getMemberIds(){return memberIds;} public void setMemberIds(List<Long> value){memberIds=value==null?new ArrayList<>():new ArrayList<>(value);}
}