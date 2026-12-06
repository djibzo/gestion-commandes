package com.gestioncommandes.dao;

import com.gestioncommandes.entity.Client;

import java.util.List;
import java.util.Optional;

public interface ClientDao {

    List<Client> findAll();

    Optional<Client> findById(Long id);

    Optional<Client> findByEmail(String email);

    Client save(Client client);

    void delete(Client client);
}
