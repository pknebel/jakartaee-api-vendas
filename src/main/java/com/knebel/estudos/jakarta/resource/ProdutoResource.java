package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.converter.ProdutoConverter;
import com.knebel.estudos.jakarta.model.Produto;
import com.knebel.estudos.jakarta.resource.dto.ProdutoDTO;
import com.knebel.estudos.jakarta.service.IService;
import com.knebel.estudos.jakarta.service.ProdutoService;
import jakarta.inject.Inject;

public class ProdutoResource extends AbstractResource<Produto, ProdutoDTO>{

    @Inject
    private ProdutoService service;

    @Inject
    private ProdutoConverter converter;

    @Override
    public IService<Produto> getService() {
        return service;
    }

    @Override
    public IConverter<Produto, ProdutoDTO> getConverter() {
        return converter;
    }
}
