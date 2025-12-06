package com.freelancingplatform.freelancer.bid.repository;
import java.util.List;
import com.freelancingplatform.freelancer.bid.entity.BidEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BidRepository  extends JpaRepository <BidEntity ,Integer> {
    List<BidEntity> findByProject_projectId(Integer projectId);
    int countByProject_projectId(Integer projectId);
}
