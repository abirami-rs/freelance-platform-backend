package com.freelancingplatform.freelancer.freelance.service;

import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import java.util.List;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;

import org.springframework.http.ResponseEntity;

public interface FreelancerService {
    FreelancerEntity getFreelancerDetails(Integer id);
    List<FreelancerEntity> getAllFreelancers();
    List<FreelancerEntity> getFreelancersByRating(double rating);
    List<FreelancerEntity> getFreelancersByAvailability(String availability);
    FreelancerEntity createFreelancer(FreelancerEntity freelancer);
    FreelancerEntity updateFreelancer(Integer freelancerId,FreelancerEntity freelancer);
    FreelancerEntity updateSkill(Integer id ,String skills);
    void deleteFreelancer(Integer id);
    FreelancerEntity updateReview(Integer id,String review);
    FreelancerEntity updateRating(Integer id,Double rating);
    boolean isFreelancerAvailable(Integer id);
    List<FreelancerEntity> getFreelancersByExperience(String experience);
    List<ProjectEntity> getProjectsByFreelancer(Integer id);
    double getRatingForFreelancer(Integer id);
    boolean assignProjectToFreelancer(Integer freelancerId, Integer projectId);
    FreelancerEntity updateAvailability(Integer freelancerId, String availability);
    FreelancerEntity addProject(ProjectEntity project,Integer id);
    FreelancerEntity removeProject( ProjectEntity  project,Integer freelancerId);


}
