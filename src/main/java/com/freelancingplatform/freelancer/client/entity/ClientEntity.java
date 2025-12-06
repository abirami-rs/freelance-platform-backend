//package com.freelancingplatform.freelancer.client.entity;
package com.freelancingplatform.freelancer.client.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;


@Entity
@Table(name="clients")


public class ClientEntity {




        @Id
        @GeneratedValue(strategy=GenerationType.IDENTITY)
        @Column(name="client_id")
        private int clientId;
        @Column (name="client_name")
        private String clientName;
        @Email(message="Email is not valid")
        @Column (name="client_email")
        private  String clientEmail;
        @Column(name="client_description",length = 500)
        private String clientDescription;

        @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
        @Column(name = "phone_number", length = 10)
        private String clientPhoneNumber;
        @Column(name = "created_at")
        private LocalDateTime createdAt;
        @Column(name = "updated_at")
        private LocalDateTime updatedAt;


        public ClientEntity() {
        }


        public ClientEntity(int clientId,String clientName,String clientEmail) {
            this.clientId = clientId;
            this.clientName = clientName;
            this.clientEmail = clientEmail;
        }
        public int getClientId(){
            return clientId;
        }
        public void setClientId(int clientId){
            this.clientId=clientId;
        }
        public String getClientEmail(){
            return clientEmail;
        }
        public void setClientEmail(String clientEmail){
            this.clientEmail=clientEmail;

        }
        public String getClientName(){
            return clientName;
        }
        public void setClientName(String clientName){
            this.clientName=clientName;
        }

        public String getClientDescription(){
            return clientDescription;
        }
        public void setClientDescription(String description){
            this.clientDescription=description;
        }
        public String getClientPhoneNumber(){
            return clientPhoneNumber;
        }
        public void setClientPhoneNumber(String clientPhoneNumber){
            this.clientPhoneNumber= clientPhoneNumber;
        }



    }

