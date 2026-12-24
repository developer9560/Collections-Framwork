package org.collections.Repository;

import org.collections.Iterable.MyCollection;

public interface Repository <T, ID>{
    T save (T entity, ID id);
    T findById(ID id);
    MyCollection<T> findAll();
    boolean deleteById(ID id);
    boolean existsById(ID id);
    int count();


}
