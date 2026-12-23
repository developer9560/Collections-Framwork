package org.collections.Iterable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MyCollection <T> implements Iterable<T> {
    private Object[] data = new Object[5];
    private int size = 0;
    public void add(T value){
        if(size == data.length){
            grow();
        }
        data[size++] = value;
    }
    private void grow(){
        Object[] newData = new Object[data.length * 2];

        for(int i = 0; i<size; i++){
            newData[i]= data[i];
        }
        data = newData;
    }
    private void checkIndex(int index){
        if(index < 0 || index>=size){
            throw new IndexOutOfBoundsException("Invalid Index : "+index);
        }
    }

    public T get(int index){
        checkIndex(index);
        return (T) data[index];
    }
    public T set(int index, T value){
        T oldValue = get(index);
        data[index] = value;
        return oldValue;
    }
    public T remove(int index){
        T removedValue = get(index);
        for(int i = index; i<size-1; i++){
            data[i]= data[i+1];
        }
        data[--size]=null;
        return removedValue;
    }
    public boolean contains(T value){
        for(int i = 0; i<size; i++){
            if(Objects.equals(data[i],value)){
                return true;
            }
        }
        return false;
    }
    public int size(){
        return size;
    }
    public int capacity(){
        return data.length;
    }
    public boolean isEmpty(){
        return size ==0;
    }

    private class MyIterator implements  Iterator<T>{
        private int cursor = 0;

        @Override
        public boolean hasNext() {
            return cursor <size;
        }

        @Override
        public T next() {
            if(!hasNext()){
                throw new NoSuchElementException();
            }
            return get(cursor++);
        }
    }

    @Override
    public Iterator<T> iterator(){
        return new MyIterator();
    }

    public int indexOf(T value){
        for(int i = 0; i<size; i++){
            if(Objects.equals(value,data[i])){
                return i;
            }
        }
        return  -1;
    }
    public int lastIndexOf(T value){
        for(int i = size-1; i>=0; i--){
            if(Objects.equals(value,data[i])){
                return i;
            }
        }
        return -1;
    }
    public void clear(){
        for(int i = 0; i<size; i++){
            data[i]=null;
        };
        size=0;
    }
    public void add(int index, T value){
        if(index<0 || index >size){
            throw new IndexOutOfBoundsException(
                    "Invalid Index" + index
            );
        }
        if(size==data.length){
            grow();
        }
        for(int i = size ; i>index; i--){
            data[i]= data[i-1];
        }
        data[index]=value;
        size++;

    }
    boolean removeValue(T value){
        int index = indexOf(value);
        if(index==-1)return  false;
        remove(index);
        return true;
    }
    public void reverse(){
        int left = 0;
        int right= size-1;
        while(left<=right){
            T temp = (T) data[left];
            data[left] = data[right];
            data[right]=temp;
            left++;
            right--;
        }

    }

}
