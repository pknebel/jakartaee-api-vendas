package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.converter.UsuarioConverter;
import com.knebel.estudos.jakarta.model.Usuario;
import com.knebel.estudos.jakarta.resource.dto.UsuarioDTO;
import com.knebel.estudos.jakarta.service.IService;
import com.knebel.estudos.jakarta.service.UsuarioService;
import jakarta.inject.Inject;

public class UsuarioResource extends AbstractResource<Usuario, UsuarioDTO>{

    @Inject
    private UsuarioService service;

    @Inject
    private UsuarioConverter converter;

    @Override
    public IService<Usuario> getService() {
        return service;
    }

    @Override
    public IConverter<Usuario, UsuarioDTO> getConverter() {
        return converter;
    }
}
