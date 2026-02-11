package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.ItemPedidoVenda;

public class ItemPedidoVendaRepository extends AbstractRepository<ItemPedidoVenda>{
    @Override
    public Class<ItemPedidoVenda> getEntityClass() {
        return ItemPedidoVenda.class;
    }
}
