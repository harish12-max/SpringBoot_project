package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "developers")
public class Developer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="name" ,
            nullable = false ,
            length = 100)
    private String name;

    @Column(name ="email" ,
            unique = true ,
            nullable = false)
    private String email;

    @Column(name="phoneNumber",
            unique = true,
            nullable = false,
            length = 255)
    private String phoneNumber;

    @Column(name="bio" ,
            nullable = false,
            length = 1000)
    private String bio;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name ="developer_skills",
                     joinColumns = @JoinColumn(name="id")
                      )
    private List<String> skills;
    private String linkedInURL;
    private String gitHubURL;

    @Column(name ="updated_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate() {
        createdAt = LocalDateTime.now();
    }

    public Developer() {
        this.createdAt = LocalDateTime.now();
    }

    public Developer(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = LocalDateTime.now();
        this.skills = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getBio() {
        return bio;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
    public List<String> getSkills() {
        return skills;
    }
//    public void setSkills(List<String> skills) {
//        this.skills = skills;
//    }

    public void addSkills(List<String> skills) {
        if(this.skills == null) {
            this.skills = new ArrayList<>();
        }

        this.skills.addAll(skills);
    }

    public void addSkill(String skill) {
        if(this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skill);
    }


}
