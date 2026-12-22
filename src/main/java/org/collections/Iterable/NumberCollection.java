package org.collections.Iterable;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class NumberCollection implements Iterable<Integer>{
    private final int[] data = new int[10];
    private  int size = 0;

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int cursor = 0;
            @Override
            public boolean hasNext() {
                return cursor < size;

            }

            @Override
            public Integer next() {
                if(!hasNext()){
                    throw new NoSuchElementException();

                }
                return data[cursor++];
            }
        };

    }

    public int size( ){
        return size ;
    }

    public  boolean isEmpty(){
        return size == 0;
    }

    public void add(int value){
        if(size== data.length){
            throw new IllegalStateException(
                    "Collection is full"
            );
        }
        data[size++] = value;
    }


}
