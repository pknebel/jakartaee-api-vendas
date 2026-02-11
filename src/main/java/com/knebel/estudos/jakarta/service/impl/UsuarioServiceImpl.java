package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.Usuario;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.repository.UsuarioRepository;
import com.knebel.estudos.jakarta.service.UsuarioService;
import jakarta.inject.Inject;

public class UsuarioServiceImpl extends IServiceImpl<Usuario> implements UsuarioService {

    @Inject
    private UsuarioRepository repository;

    @Override
    public AbstractRepository<Usuario> getRepository() {
        return repository;
    }
}
