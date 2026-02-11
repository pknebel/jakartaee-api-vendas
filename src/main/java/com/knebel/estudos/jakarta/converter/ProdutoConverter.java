package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.Produto;
import com.knebel.estudos.jakarta.resource.dto.ProdutoDTO;

public class ProdutoConverter implements IConverter<Produto, ProdutoDTO>{

    @Override
    public Produto convertToEntity(ProdutoDTO dto) {
        Produto entity = new Produto();
        entity.setId(dto.getId());
        entity.setDescricao(dto.getDescricao());

        return entity;
    }

    @Override
    public ProdutoDTO convertToDTO(Produto entity) {
        ProdutoDTO dto = new ProdutoDTO();
        dto.setId(entity.getId());
        dto.setDescricao(entity.getDescricao());

        return dto;
    }
}
