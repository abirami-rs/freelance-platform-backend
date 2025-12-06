package com.freelancingplatform.freelancer.bid.service;

import com.freelancingplatform.freelancer.bid.entity.BidEntity;

import java.util.List;

public interface BidService {
    BidEntity createBid(BidEntity bid);
    List<BidEntity> getAllBids();
    List<BidEntity> getBidByProjectId(Integer projectId);
    BidEntity updateBid( BidEntity bid, Integer bidId);
    void acceptBid(BidEntity bid ,Integer bidId);
    void rejectBid(Integer bidId);
    BidEntity getBidById(Integer bidId);
    void deleteBid(Integer  bidId);

    int getBidCountForProject(Integer project_Id);





}
