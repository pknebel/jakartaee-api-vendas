package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.Usuario;
import com.knebel.estudos.jakarta.resource.dto.UsuarioDTO;

public class UsuarioConverter implements IConverter<Usuario, UsuarioDTO>{

    @Override
    public Usuario convertToEntity(UsuarioDTO dto) {
        Usuario entity = new Usuario();
        entity.setId(dto.getId());
        entity.setLogin(dto.getLogin());
        entity.setSenha(dto.getSenha());
        entity.setAtivo(dto.getAtivo());

        return entity;
    }

    @Override
    public UsuarioDTO convertToDTO(Usuario entity) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entity.getId());
        dto.setLogin(entity.getLogin());
        dto.setSenha(entity.getSenha());
        dto.setAtivo(entity.getAtivo());

        return dto;
    }
}
