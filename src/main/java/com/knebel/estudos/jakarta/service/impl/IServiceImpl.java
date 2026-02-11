package com.knebel.estudos.jakarta.service.impl;

import com.knebel.estudos.jakarta.model.AbstractModel;
import com.knebel.estudos.jakarta.repository.AbstractRepository;
import com.knebel.estudos.jakarta.service.IService;

import java.util.List;

public abstract class IServiceImpl<T extends AbstractModel> implements IService<T> {

    public T find(Long id){
        return getRepository().find(id);
    }

    public List<T> findAll(){
        return getRepository().findAll();
    }

    public void persist(T entity){
        getRepository().persist(entity);
    }

    public void update(T entity){
        getRepository().merge(entity);
    }

    public void delete(Long id){
        T entity = getRepository().find(id);
        if (entity == null){
            return;
        }
        getRepository().remove(entity);
    }

    public abstract AbstractRepository<T> getRepository();

}
