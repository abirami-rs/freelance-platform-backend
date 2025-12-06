package com.freelancingplatform.freelancer.freelance.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;

import lombok.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter

@Table(name="freelancer")
public class FreelancerEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    @Column(name="freelancer_id")
    private int freelancerId;
    @NotBlank(message="Name is required")
    @Column(name="freelancer_name")
    private String name;
    @Column(name="domain_description")
    private String domainDescription;
    @Column (name="skills")
    private String skills;
    @Column(name="experience")
    private String experience;
    @Column(name="projects_done")
    private int projectsDone;
    @Max(value=5,message="Rating should not be more than 5")
    @Column(name="rating")
    private double rating;
    @NotBlank(message="Phone number is required")
    @Pattern(regexp="^[0-9]{10}$", message = "Phone number must be 10 digits")
    @Column(name="phone_no")
    private String phoneNumber;
    @Email(message="Email should be valid")
    @Column(name="email")
    private String email;
    @Column(name="about_me")
    private String aboutMe;
    @Column (name="is_available")
    private boolean isAvailable;


    @Column (name="availability")
    private String availability;
    @Column (name="created_at")
    private LocalDateTime createdAt;
    @Column (name="review")
    private String review;
    @JsonIgnore
    @OneToMany(mappedBy="freelancer")
    private List<ProjectEntity> projects;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;





}

