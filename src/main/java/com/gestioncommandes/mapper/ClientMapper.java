package com.gestioncommandes.mapper;

import com.gestioncommandes.dto.ClientResponse;
import com.gestioncommandes.entity.Client;

public final class ClientMapper {

    private ClientMapper() {
    }

    public static ClientResponse toResponse(Client client) {
        return new ClientResponse(client.getId(), client.getFirstname(), client.getLastname(), client.getEmail());
    }
}
