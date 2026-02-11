package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.PedidoVenda;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.repository.PedidoVendaRepository;
import com.knebel.estudos.jakarta.service.PedidoVendaService;
import jakarta.inject.Inject;

public class PedidoVendaServiceImpl extends IServiceImpl<PedidoVenda> implements PedidoVendaService {

    @Inject
    private PedidoVendaRepository repository;

    @Override
    public AbstractRepository<PedidoVenda> getRepository() {
        return repository;
    }
}
