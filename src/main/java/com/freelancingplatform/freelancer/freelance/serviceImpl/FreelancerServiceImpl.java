package com.freelancingplatform.freelancer.freelance.serviceImpl;

import com.freelancingplatform.freelancer.freelance.service.FreelancerService;
import com.freelancingplatform.freelancer.freelance.exception.FreelancerNotFoundException;
import com.freelancingplatform.freelancer.freelance.repository.FreelancerRepository;
import com.freelancingplatform.freelancer.project.repository.ProjectRepository;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import java.util.List;
import java.util.Optional;
import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import com.freelancingplatform.freelancer.project.exception.ProjectNotFoundException;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;


@Service
public class FreelancerServiceImpl implements FreelancerService{
    @Autowired
    FreelancerRepository freelancerRepository;
    @Autowired
    private ProjectRepository projectRepository;

    public FreelancerEntity getFreelancerDetails(Integer id){
        return freelancerRepository.findById(id)
                .orElseThrow(() -> new FreelancerNotFoundException("Freelancer not found for this id " + id));
    }

    public List<FreelancerEntity> getAllFreelancers(){
        return freelancerRepository.findAll();
    }
    public List<FreelancerEntity> getFreelancersByRating(double rating){
        return freelancerRepository.findByRating(rating);
    }
    public List<FreelancerEntity> getFreelancersByAvailability(String availability){
        return freelancerRepository.findByAvailability(availability);
    }
    public FreelancerEntity createFreelancer(FreelancerEntity freelancer){

        return freelancerRepository.save(freelancer);
    }
    public FreelancerEntity updateFreelancer(Integer freelancerId,FreelancerEntity freelancer) {
        FreelancerEntity updatefreelancer = freelancerRepository.findById(freelancerId)
                .orElseThrow(() -> new FreelancerNotFoundException("Freelancer not found for this id" + freelancerId));
        updatefreelancer.setName(freelancer.getName());
        updatefreelancer.setDomainDescription(freelancer.getDomainDescription());
        updatefreelancer.setSkills(freelancer.getSkills());
        updatefreelancer.setExperience(freelancer.getExperience());
        updatefreelancer.setProjectsDone(freelancer.getProjectsDone());
        updatefreelancer.setPhoneNumber(freelancer.getPhoneNumber());
        updatefreelancer.setEmail(freelancer.getEmail());
        updatefreelancer.setAboutMe(freelancer.getAboutMe());
        return freelancerRepository.save(updatefreelancer);
    }
    public FreelancerEntity updateSkill(Integer freelancerId,String skills){
        FreelancerEntity updateSkills=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found for this id"+freelancerId));
        updateSkills.setSkills(skills);
        return freelancerRepository.save(updateSkills);
    }
    public void deleteFreelancer(Integer freelancerId){
        freelancerRepository.deleteById(freelancerId);
    }
    public FreelancerEntity updateReview(Integer freelancerId,String review){
        FreelancerEntity updateReview=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found for this id"+freelancerId));
        updateReview.setReview(review);
        return freelancerRepository.save(updateReview);
    }
    public FreelancerEntity updateRating(Integer freelancerId,Double rating){
        FreelancerEntity updateRating=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found for this id"+freelancerId));
        updateRating.setRating(rating);
        return freelancerRepository.save(updateRating);
    }
    public boolean isFreelancerAvailable(Integer freelancerId){
        Optional<FreelancerEntity> existing = freelancerRepository.findById(freelancerId);
        if (existing.isPresent()) {
            return true;
        } else {
            return false;
        }

    }
    public List<FreelancerEntity> getFreelancersByExperience(String experience){
        return freelancerRepository.findByExperience(experience);

    }
    public double getRatingForFreelancer(Integer freelancerId){
        return freelancerRepository.findRatingById(freelancerId);
    }
    public FreelancerEntity updateAvailability(Integer freelancerId,String availability){
        FreelancerEntity updateAvailability=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found for this id"+freelancerId));
        updateAvailability.setAvailability(availability);
        return freelancerRepository.save(updateAvailability);

    }
    public List<ProjectEntity> getProjectsByFreelancer(Integer freelancerId){
        return projectRepository.findByFreelancerFreelancerId(freelancerId);
    }
    public FreelancerEntity addProject(ProjectEntity project,Integer freelancerId){
        FreelancerEntity freelancer=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found"));
        freelancer.getProjects().add(project);
        project.setFreelancer(freelancer);
        projectRepository.save(project);
        return freelancerRepository.save(freelancer);

    }
    public FreelancerEntity removeProject(ProjectEntity project,Integer freelancerId){
        FreelancerEntity freelancer=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer not found for this id"+freelancerId));
        freelancer.getProjects().remove(project);
        project.setFreelancer(null);
        projectRepository.save(project);
        return freelancerRepository.save(freelancer);

    }
    public boolean assignProjectToFreelancer(Integer freelancerId, Integer projectId){
        FreelancerEntity freelancer=freelancerRepository.findById(freelancerId)
                .orElseThrow(()->new FreelancerNotFoundException("Freelancer Not Found"+freelancerId));
        ProjectEntity project=projectRepository.findById(projectId)
                .orElseThrow(()->new ProjectNotFoundException("Project Not Found"+projectId));
        freelancer.getProjects().add(project);
        project.setFreelancer(freelancer);
        projectRepository.save(project);
        freelancerRepository.save(freelancer);

        return true;
    }



}
