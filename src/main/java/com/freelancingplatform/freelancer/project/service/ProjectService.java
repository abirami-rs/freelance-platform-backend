package com.freelancingplatform.freelancer.project.service;
import com.freelancingplatform.freelancer.project.repository.ProjectRepository;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import java.util.List;

public interface ProjectService {
    ProjectEntity createProject(ProjectEntity project);
    void deleteProject(Integer id);
    ProjectEntity updateProject(Integer id,ProjectEntity project);
    List<ProjectEntity> getAllprojects();
    ProjectEntity getProjectsById(int projectId);
    List<ProjectEntity> getProjectsByStatus(String status);
    List<ProjectEntity> getProjectsByClientId(Integer clientId);
    List<ProjectEntity> searchProjectsByTitle(String keyword);
    List<ProjectEntity> getProjectsByBudgetRange(double min, double max);
    ProjectEntity markProjectAsCompleted(Integer projectId);
    ProjectEntity assignFreelancer(Integer projectId, Integer freelancerId);


}
