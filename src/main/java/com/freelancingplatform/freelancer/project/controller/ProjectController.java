package com.freelancingplatform.freelancer.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import com.freelancingplatform.freelancer.project.service.ProjectService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
public class ProjectController {


    private final ProjectService projectService;

    // ✅ Constructor injection (recommended way instead of @Autowired)
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }


    @GetMapping("/projects")
    public List<ProjectEntity> getAllProjects() {
        return projectService.getAllprojects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<ProjectEntity> getProjectsById(@PathVariable Integer id) {
        ProjectEntity project=projectService.getProjectsById(id);
        return ResponseEntity.ok(project);
    }

    @GetMapping("/search/{keyword}")
    public List<ProjectEntity> searchProjectsByTitle(@PathVariable String keyword) {
        return projectService.searchProjectsByTitle(keyword);
    }

    @PostMapping("/projects")
    public ProjectEntity createProject(@RequestBody ProjectEntity project) {
        return projectService.createProject(project);
    }
    @DeleteMapping("/projects/{id}")
    public void deleteProject(@PathVariable Integer id){
        projectService.deleteProject(id);
    }
    @PutMapping("/projects/{id}")
    public ProjectEntity updateProject(@PathVariable Integer id,@RequestBody ProjectEntity project){
        return projectService.updateProject(id,project);
    }
    @GetMapping("/projects/status/{status}")
    public List<ProjectEntity> getProjectsByStatus(@PathVariable String status){
        return projectService.getProjectsByStatus(status);
    }

    @GetMapping("/projects/client/{clientId}")
    public List<ProjectEntity> getProjectsByClientId(@PathVariable Integer clientId){
        return projectService.getProjectsByClientId(clientId);
    }
    @GetMapping("/projects/budget/{min}/{max}")
    public List<ProjectEntity> getProjectsByBudgetRange(@PathVariable double min, @PathVariable double max){
        return projectService.getProjectsByBudgetRange(min,max);
    }
    @PutMapping("/projects/{id}/completed")
    public ProjectEntity markProjectAsCompleted(@PathVariable Integer id){
        return projectService.markProjectAsCompleted(id);
    }
    @GetMapping("/projects/{project_id}/assign/{freelancer_id}")
    public ProjectEntity assignFreelancer(@PathVariable ("project_id") Integer projectId,@PathVariable ("freelancer_id")Integer freelancerId){
        return projectService.assignFreelancer(projectId,freelancerId);
    }


}

