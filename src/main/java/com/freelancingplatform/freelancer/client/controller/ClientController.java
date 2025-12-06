package com.freelancingplatform.freelancer.client.controller;

import com.freelancingplatform.freelancer.client.entity.ClientEntity;
import com.freelancingplatform.freelancer.client.serviceImp.ClientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;




import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;


    @RestController


    public class ClientController {
        @Autowired
        ClientServiceImpl clientService;
        @GetMapping("/clients")
        public List<ClientEntity> getAllClient()

        {
            return clientService.getAllClient();
        }

        @GetMapping("/clients/{id}")
        public  ClientEntity getClientById(@PathVariable Integer id){
            return clientService.getClientById(id);

        }
        @PostMapping("/create")
        public ClientEntity createClient(@RequestBody ClientEntity client){
            return clientService.createClient(client);

        }
        @PutMapping("/clients/update/{id}")
        public ClientEntity updateClient(@PathVariable Integer id,@RequestBody ClientEntity client){
            return clientService.updateClient(id,client);

        }
        @DeleteMapping("/clients/delete/{id}")
        public boolean deleteClient(@PathVariable Integer id) {
            return clientService.deleteById(id);
        }

    }





