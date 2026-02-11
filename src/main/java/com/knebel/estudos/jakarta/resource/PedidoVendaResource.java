package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.converter.PedidoVendaConverter;
import com.knebel.estudos.jakarta.model.PedidoVenda;
import com.knebel.estudos.jakarta.resource.dto.PedidoVendaDTO;
import com.knebel.estudos.jakarta.service.IService;
import com.knebel.estudos.jakarta.service.PedidoVendaService;
import jakarta.inject.Inject;

public class PedidoVendaResource extends AbstractResource<PedidoVenda, PedidoVendaDTO>{

    @Inject
    private PedidoVendaService service;

    @Inject
    private PedidoVendaConverter converter;

    @Override
    public IService<PedidoVenda> getService() {
        return service;
    }

    @Override
    public IConverter<PedidoVenda, PedidoVendaDTO> getConverter() {
        return converter;
    }
}
