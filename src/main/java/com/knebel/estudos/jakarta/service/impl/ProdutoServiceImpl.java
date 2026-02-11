package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.Produto;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.repository.ProdutoRepository;
import com.knebel.estudos.jakarta.service.ProdutoService;

public class ProdutoServiceImpl extends IServiceImpl<Produto> implements ProdutoService {

    private ProdutoRepository repository;

    @Override
    public AbstractRepository<Produto> getRepository() {
        return repository;
    }
}
