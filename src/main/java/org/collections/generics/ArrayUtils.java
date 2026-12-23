package org.collections.generics;

import java.util.Objects;

public class ArrayUtils {

    public static <T> void printArray(T[] array){
        for(T value : array){
            System.out.println(value + " ");
        }
        System.out.println();
    }
    public static <T> T first(T[] array){
        if(array.length==0){
            throw new IllegalArgumentException("Array is Empty");
        }
        return array[0];
    }
    public static <T> void swap(T[] array, int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    public static  <T> int count(T[] array, T target){
        int count = 0;
        for(T value : array){
            if(Objects.equals(value,target)){
                count++;
            }
        }
        return count;
    }

    static void main() {
        Integer[] numers = {10,20,30,20};
        String[] names = {"Suraj","Rahul","Aman"};
        printArray(numers);
        printArray(names);
        System.out.println(first(names));
        System.out.println(count(numers, 20));
        swap(numers,0,2);
        printArray(numers);
    }
}
