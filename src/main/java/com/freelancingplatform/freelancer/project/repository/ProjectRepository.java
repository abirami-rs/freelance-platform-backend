package com.freelancingplatform.freelancer.project.repository;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<ProjectEntity,Integer>{
    List<ProjectEntity> findByBudget(double budget);
    List<ProjectEntity> findByBudgetBetween(Double minBudget, Double maxBudget);
    List<ProjectEntity> findByTimePeriod(String timePeriod);
    List<ProjectEntity> findByProjectTitleContaining(String keyword);
    List <ProjectEntity> findByprojectStatus(String status);
    List<ProjectEntity> findByClient_ClientId(Integer clientId);
    List<ProjectEntity> findByFreelancerFreelancerId(Integer freelancerId);

}
