package org.collections.Repository;

import org.collections.Iterable.MyCollection;

import java.util.Objects;

public class InMemoryRepository <T, ID> implements  Repository<T, ID>{

    private record Entry<T,ID>(ID id, T entity){

    }
    private final MyCollection<Entry<T,ID>> data = new MyCollection<>();

    private int findIndex(ID id){
        Objects.requireNonNull(id,"ID cannot be null");

        for(int i = 0; i<data.size(); i++){
            Entry<T, ID> entry = data.get(i);
            if(Objects.equals(entry.id(),id)){
                return i;
            }
        }
        return -1;
    }

    @Override
    public T save(T entity, ID id){

        Objects.requireNonNull(entity, "Entity cannot be null");
        int index = findIndex(id);
        Entry<T,ID> newEntry = new Entry<>(id, entity);
        if(index == -1){
            data.add(newEntry);
        }else {
            data.set(index, newEntry);
        }
        return entity;
    }

    @Override
    public T findById(ID id){
        int index = findIndex(id);
        if(index == -1) return null;
        return data.get(index).entity();
    }
    @Override
    public MyCollection<T> findAll() {

        MyCollection<T> result = new MyCollection<>();

        for (Entry<T, ID> entry : data) {
            result.add(entry.entity());
        }

        return result;
    }
    @Override
    public boolean deleteById(ID id) {

        int index = findIndex(id);

        if (index == -1) {
            return false;
        }

        data.remove(index);

        return true;
    }
    @Override
    public boolean existsById(ID id) {
        return findIndex(id) != -1;
    }

    @Override
    public int count() {
        return data.size();
    }
}
