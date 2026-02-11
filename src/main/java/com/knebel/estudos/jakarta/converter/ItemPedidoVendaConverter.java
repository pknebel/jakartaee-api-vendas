package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.ItemPedidoVenda;
import com.knebel.estudos.jakarta.repository.PedidoVendaRepository;
import com.knebel.estudos.jakarta.resource.dto.ItemPedidoVendaDTO;
import com.knebel.estudos.jakarta.resource.dto.ProdutoDTO;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

public class ItemPedidoVendaConverter implements IConverter<ItemPedidoVenda, ItemPedidoVendaDTO>{

    @Inject
    private PedidoVendaRepository pedidoVendaRepository;

    @Inject
    private ProdutoConverter produtoConverter;

    @Override
    public ItemPedidoVenda convertToEntity(ItemPedidoVendaDTO dto) {
        ItemPedidoVenda entity = new ItemPedidoVenda();
        entity.setId(dto.getId());
        entity.setPedidoVenda(pedidoVendaRepository.find(dto.getIdPedidoVenda()));
        entity.setProduto(produtoConverter.convertToEntity(dto.getProduto()));
        entity.setQuantidade(dto.getQuantidade());
        entity.setValorUnitario(dto.getValorUnitario());
        entity.setDataCadastro(LocalDateTime.now());

        return entity;
    }

    @Override
    public ItemPedidoVendaDTO convertToDTO(ItemPedidoVenda entity) {
        ItemPedidoVendaDTO dto = new ItemPedidoVendaDTO();
        dto.setId(entity.getId());
        dto.setIdPedidoVenda(entity.getPedidoVenda().getId());
        dto.setProduto(produtoConverter.convertToDTO(entity.getProduto()));
        dto.setQuantidade(entity.getQuantidade());
        dto.setValorUnitario(entity.getValorUnitario());
        dto.setDataCadastro(LocalDateTime.now());

        return dto;
    }
}