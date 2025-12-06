package com.freelancingplatform.freelancer.project.serviceImpl;
import com.freelancingplatform.freelancer.client.repository.ClientRepository;
import com.freelancingplatform.freelancer.project.service.ProjectService;
import com.freelancingplatform.freelancer.project.repository.ProjectRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import com.freelancingplatform.freelancer.freelance.repository.FreelancerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.freelancingplatform.freelancer.client.entity.ClientEntity;
import com.freelancingplatform.freelancer.project.exception.ProjectNotFoundException;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import java.time.LocalDateTime;
import com.freelancingplatform.freelancer.freelance.exception.FreelancerNotFoundException;
@Service
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    ProjectRepository projectRepository;
    @Autowired
    private FreelancerRepository freelancerRepository;
    @Autowired
    private ClientRepository clientRepository;



    @Override
    public List<ProjectEntity> getAllprojects() {
        return projectRepository.findAll();
    }

    @Override
    public ProjectEntity getProjectsById(int projectId) {

        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project for this id" + projectId + " is not found"));
    }
    @Override
    public List<ProjectEntity> searchProjectsByTitle(String keyword) {
        return projectRepository.findByProjectTitleContaining(keyword);
    }

    @Override
    public ProjectEntity createProject(ProjectEntity project) {
        ClientEntity client=clientRepository.findById(project.getClient().getClientId())
                .orElseThrow(()->new RuntimeException("Client Id Not Found"));
        FreelancerEntity freelancer=freelancerRepository.findById(project.getFreelancer().getFreelancerId())
                        .orElseThrow(()->new FreelancerNotFoundException("Freelancer Not Found"));
       project.setFreelancer(freelancer);
        project.setClient(client);
        project.setCreatedAt(LocalDateTime.now());
        project.setStatus("Open");
        return projectRepository.save(project);
    }


    @Override
    public void deleteProject(Integer id) {
        ProjectEntity project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project with id " + id + " not found"));
        projectRepository.delete(project);
    }
    @Override
    public ProjectEntity updateProject(Integer id, ProjectEntity project) {
        ProjectEntity updateProject = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project for this id" + id + " is not found"));


        updateProject.setBudget(project.getBudget());
        updateProject.setStatus(project.getProjectStatus());
        updateProject.setTimePeriod(project.getTimePeriod());
        updateProject.setProjectTitle(project.getProjectTitle());
        updateProject.setProjectDescription(project.getProjectDescription());
        updateProject.setDeadline(project.getDeadline());
        return projectRepository.save(updateProject);
    }

    @Override
    public List<ProjectEntity> getProjectsByStatus(String status) {

        return projectRepository.findByprojectStatus(status);
    }

    @Override
    public List<ProjectEntity> getProjectsByClientId(Integer clientId) {
        return projectRepository.findByClient_ClientId(clientId);
    }

    @Override
    public List<ProjectEntity> getProjectsByBudgetRange(double min, double max) {
        return projectRepository.findByBudgetBetween(min, max);
    }

    @Override
    public ProjectEntity markProjectAsCompleted(Integer projectId) {
        ProjectEntity updateStatus = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project Not Found"));
        updateStatus.setStatus("COMPLETED");
        return projectRepository.save(updateStatus);


    }
    @Override
    public ProjectEntity assignFreelancer(Integer projectId,Integer freelancerId){
        ProjectEntity project=projectRepository.findById(projectId)
                .orElseThrow(()->new ProjectNotFoundException("Project Not Found"));
        FreelancerEntity freelancer=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer Not found"));

        project.setFreelancer(freelancer);
        return projectRepository.save(project);
    }











}