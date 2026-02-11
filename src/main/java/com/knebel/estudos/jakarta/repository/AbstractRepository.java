package com.knebel.estudos.jakarta.repository;

import com.knebel.estudos.jakarta.model.AbstractModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.Objects;

public abstract class AbstractRepository<T extends AbstractModel> {

    @PersistenceContext(unitName = "PostgresDS")
    private EntityManager entityManager;

    public abstract Class<T> getEntityClass();

    public void persist(T entity){
        entityManager.persist(entity);
    }

    public void merge(T entity){
        entityManager.merge(entity);
    }

    public void remove(T entity){
        if (Objects.nonNull(entity)) {
            entityManager.remove(entity);
        }
    }

    public T find(Long id){
        return entityManager.find(getEntityClass(), id);
    }

    public List<T> findAll(){
        return entityManager.createQuery("SELECT t FROM " + getEntityClass().getSimpleName() + " t", getEntityClass()).getResultList();
    }


}
