package org.collections.Iterable;

import java.util.Iterator;

public class Main {

    static void main(String[] args) {
        NumberCollection numbers = new NumberCollection();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println("Size: " + numbers.size());
        System.out.println("\nUsing enhanced for loop");
        for(Integer number: numbers){
            System.out.print(number + " ");
        }
        System.out.println();
        System.out.println();

        Iterator<Integer> iterator = numbers.iterator();
        System.out.println("\n Using Iterator");
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        System.out.println( "\nUsing forEach");
        numbers.forEach(System.out::println);

    }
}
