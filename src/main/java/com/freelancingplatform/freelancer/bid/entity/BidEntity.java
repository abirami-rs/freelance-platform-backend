package com.freelancingplatform.freelancer.bid.entity;
import com.freelancingplatform.freelancer.freelance.entity.FreelancerEntity;
import com.freelancingplatform.freelancer.project.entity.ProjectEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="bids")
public class BidEntity {
   @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="bid_id")
    private int  bidId;
    @Column(name="bid_amount")
    private float bidAmount;
    @ManyToOne
    @JoinColumn(name="freelancer_id")
    private FreelancerEntity freelancer_id;
    @ManyToOne
    @JoinColumn(name="project_id")
    private ProjectEntity project_id;
    @Column(name="create_at")
    private LocalDateTime createdTime;
    @Column(name="update_at")
    private LocalDateTime updatedTime;
    @Column(name="status")
    private String status;
    public BidEntity(){

 }

  public int getBidId() {
   return bidId;
  }
     public float getBidAmount(){
      return bidAmount;
   }
   public void setBidAmount(float bidAmount){
      this.bidAmount=bidAmount;
   }
   public LocalDateTime getCreatedTime(){
     return createdTime;

}
  public String getStatus(){
     return status;
  }
  public void setStatus(String status){
     this.status=status;
  }


}
