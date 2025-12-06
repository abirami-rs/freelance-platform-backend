package com.freelancingplatform.freelancer.freelance.controller;

import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.freelancingplatform.freelancer.freelance.service.FreelancerService;
import com.freelancingplatform.freelancer.freelance.dto.UserReview;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;



@RestController


public class FreelancerController {
    private FreelancerService freelancerService;

    FreelancerController(FreelancerService freelancerService) {
        this.freelancerService = freelancerService;
    }

    @GetMapping("/freelancer/{id}")
    public FreelancerEntity getFreelancerDetails(@PathVariable Integer id) {
        return freelancerService.getFreelancerDetails(id);
    }

    @GetMapping("/freelancer")
    public List<FreelancerEntity> getAllFreelancers() {
        return freelancerService.getAllFreelancers();
    }

    @GetMapping("/freelancer/available")
    public List<FreelancerEntity> getFreelancersByAvailability(@RequestParam String availability) {
        return freelancerService.getFreelancersByAvailability(availability);
    }

    @PostMapping("/freelancer/create")
    public FreelancerEntity createFreelancer(@Valid @RequestBody FreelancerEntity freelancer) {
        return freelancerService.createFreelancer(freelancer);
    }

    @PutMapping("/freelancer/{freelancerId}")
    public FreelancerEntity updateFreelancer(@PathVariable Integer freelancerId, @RequestBody FreelancerEntity freelancer) {
        return freelancerService.updateFreelancer(freelancerId, freelancer);
    }
    @DeleteMapping("/freelancer/{freelancerId}")
    public ResponseEntity<Void> deleteFreelancer(@PathVariable Integer freelancerId) {
        freelancerService.deleteFreelancer(freelancerId);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/freelancer/{freelancerId}/review")
    public FreelancerEntity updateReview(@PathVariable Integer freelancerId,
                                         @RequestBody UserReview userReview ) {
        return freelancerService.updateReview(freelancerId, userReview.getReview());
    }

    @PutMapping("/freelancer/{freelancerId}/rating")
    public FreelancerEntity updateRating(@PathVariable Integer freelancerId, @RequestParam double rating) {
        return freelancerService.updateRating(freelancerId, rating);
    }

    @GetMapping("/freelancer/{freelancerId}/availability")
    public boolean isFreelancerAvailable(@PathVariable Integer freelancerId) {
        return freelancerService.isFreelancerAvailable(freelancerId);
    }

    @GetMapping("/freelancer/experience")
    public List<FreelancerEntity> getFreelancersByExperience(@RequestParam String experience) {
        return freelancerService.getFreelancersByExperience(experience);
    }

    @GetMapping("/freelancer/getRating/{freelancerId}")
    public double getRatingForFreelancer(@PathVariable Integer freelancerId) {
        return freelancerService.getRatingForFreelancer(freelancerId);
    }

    @PutMapping("/freelancer/{freelancerId}/availability")
    public FreelancerEntity updateAvailability(@PathVariable Integer freelancerId, @RequestParam String availability) {
        return freelancerService.updateAvailability(freelancerId, availability);
    }

    @GetMapping("/freelancer/{freelancerId}/getProjectsByFreelancer")
    public List<ProjectEntity> getProjectsByFreelancer(@PathVariable Integer freelancerId) {
        return freelancerService.getProjectsByFreelancer(freelancerId);
    }

    @PutMapping("/freelancer/{freelancerId}/addProject")
    public FreelancerEntity addProject(@RequestBody ProjectEntity project, @PathVariable Integer freelancerId) {
        return freelancerService.addProject(project, freelancerId);
    }

    @PutMapping("/freelancer/{freelancerId}/removeProject")
    public FreelancerEntity removeProject(@RequestBody ProjectEntity project, @PathVariable Integer freelancerId) {
        return freelancerService.removeProject(project, freelancerId);
    }

    @PostMapping("/freelancer/assignProject/{freelancerId}/{projectId}")
    public boolean  assignProjectToFreelancer(@PathVariable Integer freelancerId, @PathVariable Integer projectId) {
        return freelancerService.assignProjectToFreelancer(freelancerId, projectId);
    }

}