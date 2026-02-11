package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.ClienteConverter;
import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.model.Cliente;
import com.knebel.estudos.jakarta.repository.ClienteRepository;
import com.knebel.estudos.jakarta.resource.dto.ClienteDTO;
import com.knebel.estudos.jakarta.service.ClienteService;
import com.knebel.estudos.jakarta.service.IService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/cliente")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource extends AbstractResource<Cliente, ClienteDTO>{

    @Inject
    private ClienteService service;

    @Inject
    private ClienteConverter converter;

    @Override
    public IService<Cliente> getService() {
        return service;
    }

    @Override
    public IConverter<Cliente, ClienteDTO> getConverter() {
        return converter;
    }
}
