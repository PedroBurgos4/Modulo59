package com.ebac.modulo59.interfaces;

import java.util.List;

public interface interfaceCRUD<T> {
    T save(T t);
    T update(T t);
    int deleteById(int id);
    T findById(int id);
    List<T> findAll();


}
