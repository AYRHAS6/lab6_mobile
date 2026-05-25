package com.example.pizza.dao;

import java.util.List;

public interface IDao<T> {
    T create(T t);
    T update(T t);

    T findById(long id);
    List<T> findAll();
    boolean delete(long id);
}
