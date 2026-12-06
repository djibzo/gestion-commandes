package com.gestioncommandes.service.impl;

import com.gestioncommandes.dao.ClientDao;
import com.gestioncommandes.dao.OrderDao;
import com.gestioncommandes.dto.ClientRequest;
import com.gestioncommandes.dto.ClientResponse;
import com.gestioncommandes.entity.Client;
import com.gestioncommandes.exception.ConflictException;
import com.gestioncommandes.exception.ResourceNotFoundException;
import com.gestioncommandes.mapper.ClientMapper;
import com.gestioncommandes.service.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientDao clientDao;
    private final OrderDao orderDao;

    public ClientServiceImpl(ClientDao clientDao, OrderDao orderDao) {
        this.clientDao = clientDao;
        this.orderDao = orderDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponse> findAll() {
        return clientDao.findAll().stream().map(ClientMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponse findById(Long id) {
        return ClientMapper.toResponse(getClient(id));
    }

    @Override
    public ClientResponse create(ClientRequest request) {
        ensureEmailAvailable(request.email(), null);
        Client client = new Client();
        apply(client, request);
        return ClientMapper.toResponse(clientDao.save(client));
    }

    @Override
    public ClientResponse update(Long id, ClientRequest request) {
        Client client = getClient(id);
        ensureEmailAvailable(request.email(), id);
        apply(client, request);
        return ClientMapper.toResponse(clientDao.save(client));
    }

    @Override
    public void delete(Long id) {
        Client client = getClient(id);
        if (orderDao.existsByClientId(id)) {
            throw new ConflictException("Impossible de supprimer un client qui possède des commandes");
        }
        clientDao.delete(client);
    }

    private Client getClient(Long id) {
        return clientDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
    }

    private void ensureEmailAvailable(String email, Long currentId) {
        clientDao.findByEmail(email).ifPresent(existing -> {
            if (currentId == null || !currentId.equals(existing.getId())) {
                throw new ConflictException("Email déjà utilisé");
            }
        });
    }

    private void apply(Client client, ClientRequest request) {
        client.setFirstname(request.firstname().trim());
        client.setLastname(request.lastname().trim());
        client.setEmail(request.email().trim());
    }
}
