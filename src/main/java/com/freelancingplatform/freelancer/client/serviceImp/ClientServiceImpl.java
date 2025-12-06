package com.freelancingplatform.freelancer.client.serviceImp;

import com.freelancingplatform.freelancer.client.service.ClientService;
import com.freelancingplatform.freelancer.client.repository.ClientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import com.freelancingplatform.freelancer.client.exception.ClientNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import com.freelancingplatform.freelancer.client.entity.ClientEntity;
@Service
public class ClientServiceImpl implements ClientService {
    @Autowired
    ClientRepository clientRepository;
    @Override
    public List <ClientEntity> getAllClient(){

        return clientRepository.findAll();
    }
    @Override
    public ClientEntity getClientById(Integer id){


        return clientRepository.findById(id).orElse(null);
    }
    @Override
    public ClientEntity createClient(ClientEntity client){
        return clientRepository.save(client);

    }
    @Override
    public ClientEntity updateClient(Integer id,ClientEntity client){



        ClientEntity  updateClient =clientRepository.findById(id)
                .orElseThrow(()-> new ClientNotFoundException("Client not found for this"+id));
        updateClient.setClientName(client.getClientName());
        updateClient.setClientEmail(client.getClientEmail());

        return clientRepository.save(updateClient);



    }
    @Override
    public boolean deleteById(Integer id){
        if (clientRepository.existsById(id)) {
            clientRepository.deleteById(id);
            return true;
        }
        return false;
    }



}
