package com.freelancingplatform.freelancer.project.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.freelancingplatform.freelancer.client.entity.ClientEntity;
import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
@Entity
@Table (name="projects")
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private int projectId;
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private ClientEntity client;
    @Column(name = "project_title")
    private String projectTitle;
    @Column(name = "description", columnDefinition = "TEXT")
    private String projectDescription;
    @Column(name = "time_period")
    private String timePeriod;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "deadline")
    private LocalDateTime deadline;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @Column(name = "budget")
    private Double budget;
    @Column(name = "status")
    private String projectStatus;
    @ManyToOne
    @JoinColumn(name = "freelancer_id")
    private FreelancerEntity freelancer;


    public ProjectEntity() {
    }
    public ClientEntity getClient(){
        return client;
    }
    public void setClient(ClientEntity client){
        this.client=client;
    }
    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public String getProjectStatus() {
        return projectStatus;
    }

    public void setStatus(String status) {
        this.projectStatus = status;
    }

    public String getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(String timePeriod) {
        this.timePeriod = timePeriod;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public FreelancerEntity getFreelancer() {
        return freelancer;
    }

    public void setFreelancer(FreelancerEntity freelancer) {
        this.freelancer = freelancer;
    }

}





