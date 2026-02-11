package com.knebel.estudos.jakarta.service;

import com.knebel.estudos.jakarta.model.AbstractModel;

import java.util.List;

public interface IService<T extends AbstractModel>{

    public T find(Long id);

    public List<T> findAll();

    public void persist(T entity);

    public void update(T entity);

    public void delete(Long id);
}
