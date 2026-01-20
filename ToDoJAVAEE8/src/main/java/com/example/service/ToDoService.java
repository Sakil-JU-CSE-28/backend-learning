package com.example.service;

import com.example.entity.ToDo;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Transactional
public class ToDoService {

    @PersistenceContext
    EntityManager entityManager;

    public ToDo create(ToDo toDo){
        entityManager.persist(toDo);
        return toDo;
    }

    public ToDo update(ToDo toDo){
        entityManager.merge(toDo);
        return toDo;
    }

    public ToDo findById(Long id){
        return entityManager.find(ToDo.class,id);
    }

    public List<ToDo> getAll(){
        return entityManager.createQuery("SELECT t FROM ToDo t", ToDo.class).getResultList();
    }

}
