package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.Produto;

public class ProdutoRepository extends AbstractRepository<Produto>{
    @Override
    public Class<Produto> getEntityClass() {
        return Produto.class;
    }
}
