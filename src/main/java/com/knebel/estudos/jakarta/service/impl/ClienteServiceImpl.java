package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.Cliente;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.repository.ClienteRepository;
import com.knebel.estudos.jakarta.service.ClienteService;
import jakarta.inject.Inject;

public class ClienteServiceImpl extends IServiceImpl<Cliente> implements ClienteService {

    @Inject
    ClienteRepository repository;

    @Override
    public AbstractRepository<Cliente> getRepository() {
        return repository;
    }
}
