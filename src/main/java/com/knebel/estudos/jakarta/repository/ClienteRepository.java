package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.Cliente;

public class ClienteRepository extends AbstractRepository<Cliente>{

    @Override
    public Class<Cliente> getEntityClass() {
        return Cliente.class;
    }
}
