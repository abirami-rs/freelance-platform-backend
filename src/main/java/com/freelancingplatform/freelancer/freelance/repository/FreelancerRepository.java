package com.freelancingplatform.freelancer.freelance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;




public interface FreelancerRepository extends JpaRepository<FreelancerEntity,Integer>{
    List<FreelancerEntity> findByRating(double rating);
    List<FreelancerEntity> findByAvailability(String availability);
    List<FreelancerEntity> findByExperience(String experience);
    @Query("SELECT f.rating FROM FreelancerEntity f WHERE f.id=:id")
    double findRatingById(@Param ("id") Integer id);
    @Query("SELECT p FROM ProjectEntity p where p.freelancer.id=:id")
    List<ProjectEntity>  getProjectsByfreelancer(@Param ("id") Integer id);
}