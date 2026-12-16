package com.devconnect.DevConnect.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="developers")
public class Developer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="name",nullable=false,length=100) private String name;
 @Column(name="phoneNumber",nullable=false,unique=true,length=255) private String phoneNumber;
 @Column(name="email",nullable=false,unique=true,length=255) private String email;
 @Column(name="bio",nullable=false,length=1000) private String bio;
 @Column(name="city") private String city;
 @ManyToMany(fetch=FetchType.LAZY)
 @JoinTable(name="developer_skills",joinColumns=@JoinColumn(name="developer_id"),inverseJoinColumns=@JoinColumn(name="skill_id"))
 private List<Skill> skills=new ArrayList<>();
 @Column(name="linkedin_url") private String linkedInURL;
 @Column(name="github_url") private String githubInURL;
 @Column(name="years_of_experience") private Double yearsOfExperience;
 @Column(name="created_at",updatable=false) private LocalDateTime createdAt;
 @Column(name="updated_at") private LocalDateTime updatedAt;
 @OneToMany(mappedBy="projectOwner",fetch=FetchType.LAZY,cascade=CascadeType.ALL) @JsonIgnore
 private List<Project> ownedProjects=new ArrayList<>();
 @OneToMany(mappedBy="developer",fetch=FetchType.LAZY,cascade=CascadeType.ALL)
 private List<ProjectMember> joinedProjects=new ArrayList<>();
 @PrePersist protected void onCreate(){createdAt=LocalDateTime.now();}
 @PreUpdate protected void onUpdate(){updatedAt=LocalDateTime.now();}
 public Developer(){}
 public Developer(String name,String email,String phoneNumber){this.name=name;this.email=email;this.phoneNumber=phoneNumber;}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public String getBio(){return bio;} public void setBio(String bio){this.bio=bio;}
 public List<Skill> getSkills(){return skills;}
 public void setSkills(List<Skill> values){if(skills==null)skills=new ArrayList<>();else skills.clear();if(values!=null)skills.addAll(values);}
 public void addSkill(Skill skill){if(skills==null)skills=new ArrayList<>();skills.add(skill);}
 public void addSkills(List<Skill> values){if(values!=null){if(skills==null)skills=new ArrayList<>();skills.addAll(values);}}
 public String getLinkedInURL(){return linkedInURL;} public void setLinkedInURL(String value){linkedInURL=value;}
 public String getGithubInURL(){return githubInURL;} public void setGithubInURL(String value){githubInURL=value;}
 public Double getYearsOfExperience(){return yearsOfExperience;} public void setYearsOfExperience(Double value){yearsOfExperience=value;}
 public LocalDateTime getCreatedAt(){return createdAt;}
 public String getCity(){return city;} public void setCity(String city){this.city=city;}
 public void setPhoneNumber(String value){phoneNumber=value;} public String getPhoneNumber(){return phoneNumber;}
 public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime value){updatedAt=value;}
 public List<Project> getOwnedProjects(){return ownedProjects;} public void setOwnedProjects(List<Project> values){ownedProjects=values;}
 public List<ProjectMember> getJoinedProjects(){return joinedProjects;} public void setJoinedProjects(List<ProjectMember> values){joinedProjects=values;}
}