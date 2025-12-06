package com.freelancingplatform.freelancer.bid.serviceImpl;

import com.freelancingplatform.freelancer.bid.entity.BidEntity;
import com.freelancingplatform.freelancer.bid.exception.BidNotFoundException;
import com.freelancingplatform.freelancer.bid.repository.BidRepository;
import com.freelancingplatform.freelancer.bid.service.BidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BidServiceImpl implements BidService {
    @Autowired
    BidRepository bidRepository;
    @Override
    public BidEntity createBid(BidEntity bid){
       return  bidRepository.save(bid);
    }
    @Override
    public List <BidEntity> getAllBids(){
        return  bidRepository.findAll();
    }
    @Override
    public List <BidEntity> getBidByProjectId(Integer projectId){
        return bidRepository.findByProject_projectId(projectId);
    }
    @Override
    public  BidEntity updateBid( BidEntity bid, Integer bidId) {
        BidEntity updatebid = bidRepository.findById(bidId)
                .orElseThrow(() -> new BidNotFoundException("Bid Not Found for this id" + bidId));
        updatebid.setBidAmount(bid.getBidAmount());
         return bidRepository.save(updatebid);
    }
    @Override
    public void acceptBid( BidEntity bid, Integer bidId) {
        BidEntity acceptbid=bidRepository.findById(bidId).orElseThrow(()->new BidNotFoundException("Bid Not Found"));
        acceptbid.setStatus("ACCEPTED");
        bidRepository.save(acceptbid);
    }

    @Override
    public void rejectBid(Integer bidId) {
        BidEntity acceptbid=bidRepository.findById(bidId).orElseThrow(()->new BidNotFoundException("Bid Not Found"));
        acceptbid.setStatus("REJECTED");
        bidRepository.save(acceptbid);
    }


    @Override
    public BidEntity getBidById(Integer bidId) {
        return bidRepository.findById(bidId)
                .orElseThrow(() -> new BidNotFoundException("Bid Not Found for id " + bidId));
    }
   @Override
    public void deleteBid(Integer bidId) {
        bidRepository.deleteById(bidId);
    }
  @Override
    public int getBidCountForProject(Integer project_Id){
       return bidRepository.countByProject_projectId(project_Id);
    }




}
