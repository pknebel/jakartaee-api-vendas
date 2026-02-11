package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.Usuario;

public class UsuarioRepository extends AbstractRepository<Usuario>{
    @Override
    public Class<Usuario> getEntityClass() {
        return Usuario.class;
    }
}
