package com.freelancingplatform.freelancer.client.repository;



import com.freelancingplatform.freelancer.client.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

public interface  ClientRepository extends JpaRepository<ClientEntity,Integer>{



}
