package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.ItemPedidoVenda;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.repository.ItemPedidoVendaRepository;
import com.knebel.estudos.jakarta.service.ItemPedidoVendaService;
import jakarta.inject.Inject;

public class ItemPedidoServiceImpl extends IServiceImpl<ItemPedidoVenda> implements ItemPedidoVendaService {

    @Inject
    private ItemPedidoVendaRepository repository;

    @Override
    public AbstractRepository<ItemPedidoVenda> getRepository() {
        return repository;
    }
}
