package com.knebel.estudos.jakarta.converter;

import com.knebel.estudos.jakarta.model.AbstractModel;
import com.knebel.estudos.jakarta.resource.dto.AbstractDTO;

import java.util.HashSet;
import java.util.Set;

public interface IConverter<T extends AbstractModel, D extends AbstractDTO> {

    public T convertToEntity(D dto);

    public D convertToDTO(T entity);

    public default Set<T> convertToEntity(Set<D> dtos){
        Set<T> entities = new HashSet<>();
        for(D dto : dtos){
            T entity = convertToEntity(dto);
            entities.add(entity);
        }
        return entities;
    }

    public default Set<D> convertToDTO(Set<T> entities){
        Set<D> dtos = new HashSet<>();
        for(T entity : entities){
            D dto = convertToDTO(entity);
            dtos.add(dto);
        }
        return dtos;
    }

}
