package com.freelancingplatform.freelancer.client.service;



import com.freelancingplatform.freelancer.client.entity.ClientEntity;
import java.util.List;

public interface ClientService {
    List <ClientEntity> getAllClient();
    ClientEntity getClientById(Integer id);
    ClientEntity createClient(ClientEntity client);
    ClientEntity updateClient(Integer id,ClientEntity client);
    boolean deleteById(Integer id);

}