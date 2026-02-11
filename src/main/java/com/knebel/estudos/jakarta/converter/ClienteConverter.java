package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.Cliente;
import com.knebel.estudos.jakarta.resource.dto.ClienteDTO;

import java.util.Set;

public class ClienteConverter implements IConverter<Cliente, ClienteDTO>{

    @Override
    public Cliente convertToEntity(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNome(dto.getNome());
        cliente.setDataNascimento(dto.getDataNascimento());

        return cliente;
    }

    @Override
    public ClienteDTO convertToDTO(Cliente entity) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setDataNascimento(entity.getDataNascimento());

        return dto;
    }
}
