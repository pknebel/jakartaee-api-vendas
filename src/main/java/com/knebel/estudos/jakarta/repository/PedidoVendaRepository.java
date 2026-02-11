package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.PedidoVenda;

public class PedidoVendaRepository extends AbstractRepository<PedidoVenda>{
    @Override
    public Class<PedidoVenda> getEntityClass() {
        return PedidoVenda.class;
    }
}
