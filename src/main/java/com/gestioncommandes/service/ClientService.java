package com.gestioncommandes.service;

import com.gestioncommandes.dto.ClientRequest;
import com.gestioncommandes.dto.ClientResponse;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    ClientResponse findById(Long id);

    ClientResponse create(ClientRequest request);

    ClientResponse update(Long id, ClientRequest request);

    void delete(Long id);
}
