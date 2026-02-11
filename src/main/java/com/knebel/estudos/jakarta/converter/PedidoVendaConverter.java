package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.PedidoVenda;
import com.knebel.estudos.jakarta.resource.dto.PedidoVendaDTO;
import jakarta.inject.Inject;

public class PedidoVendaConverter implements IConverter<PedidoVenda, PedidoVendaDTO>{

    @Inject
    private ClienteConverter clienteConverter;

    @Inject
    private UsuarioConverter usuarioConverter;

    @Inject
    private ItemPedidoVendaConverter itemPedidoVendaConverter;

    @Override
    public PedidoVenda convertToEntity(PedidoVendaDTO dto) {
        PedidoVenda entity = new PedidoVenda();
        entity.setId(dto.getId());
        entity.setCliente(clienteConverter.convertToEntity(dto.getCliente()));
        entity.setUsuario(usuarioConverter.convertToEntity(dto.getUsuario()));
        entity.setValorTotal(dto.getValorTotal());
        entity.setItens(itemPedidoVendaConverter.convertToEntity(dto.getItens()));

        return entity;
    }

    @Override
    public PedidoVendaDTO convertToDTO(PedidoVenda entity) {
        PedidoVendaDTO dto = new PedidoVendaDTO();
        dto.setId(entity.getId());
        dto.setCliente(clienteConverter.convertToDTO(entity.getCliente()));
        dto.setUsuario(usuarioConverter.convertToDTO(entity.getUsuario()));
        dto.setValorTotal(entity.getValorTotal());
        dto.setItens(itemPedidoVendaConverter.convertToDTO(entity.getItens()));

        return dto;
    }
}
