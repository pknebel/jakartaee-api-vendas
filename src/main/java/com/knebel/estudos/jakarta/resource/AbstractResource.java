package com.knebel.estudos.jakarta.resource;

import com.knebel.estudos.jakarta.converter.IConverter;
import com.knebel.estudos.jakarta.model.AbstractModel;
import com.knebel.estudos.jakarta.resource.dto.AbstractDTO;
import com.knebel.estudos.jakarta.service.IService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

public abstract class AbstractResource<T extends AbstractModel, D extends AbstractDTO> {

    @GET
    @Path("{id}")
    public Response find(@PathParam("id") Long id){

        return Response.ok(getService().find(id)).build();
    }

    @GET
    public Response findAll(){

        return Response.ok(getService().findAll()).build();
    }

    @POST
    public Response persist(D dto){

        T entity = getConverter().convertToEntity(dto);
        getService().persist(entity);

        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    public Response update(D dto){

        T entity = getConverter().convertToEntity(dto);
        getService().update(entity);

        return Response.status(Response.Status.ACCEPTED).build();
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") Long id){

        T entity = getService().find(id);
        if (entity == null){
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        getService().delete(id);
        return Response.noContent().build();
    }

    public abstract IService<T> getService();

    public abstract IConverter<T, D> getConverter();

}
