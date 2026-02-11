package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.converter.ItemPedidoVendaConverter;
import com.knebel.estudos.jakarta.model.ItemPedidoVenda;
import com.knebel.estudos.jakarta.resource.dto.ItemPedidoVendaDTO;
import com.knebel.estudos.jakarta.service.IService;
import com.knebel.estudos.jakarta.service.ItemPedidoVendaService;
import jakarta.inject.Inject;

public class ItemPedidoVendaResorce extends AbstractResource<ItemPedidoVenda, ItemPedidoVendaDTO>{

    @Inject
    private ItemPedidoVendaService service;

    @Inject
    private ItemPedidoVendaConverter converter;

    @Override
    public IService<ItemPedidoVenda> getService() {
        return service;
    }

    @Override
    public IConverter<ItemPedidoVenda, ItemPedidoVendaDTO> getConverter() {
        return converter;
    }
}
