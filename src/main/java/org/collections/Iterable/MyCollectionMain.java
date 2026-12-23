package org.collections.Iterable;

public class MyCollectionMain {
    static void main() {
        MyCollection<Integer> numbers = new MyCollection<>();

        for(int i = 1; i<=7; i++){
            numbers.add(i* 10);
        }
        System.out.println("Size: " + numbers.size());

        System.out.println(
                "Capacity: "+ numbers.capacity()
        );

        System.out.println("Elements");

        for(int num : numbers){
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println(
                "Removed: "+ numbers.remove(2)
        );

        numbers.set(0,100);
        System.out.println(
                "Contains 40: "+ numbers.contains(40)
        );
        System.out.println("Updated elements: ");
        for(var num : numbers){
            System.out.print(num +" ");
        }
        System.out.println();

        System.out.println("Index of 20 :" + numbers.indexOf(20));
        System.out.println("LastIndex of 60: "+ numbers.lastIndexOf(60));
        numbers.add(2,200);
        numbers.removeValue(100);
        numbers.reverse();

        System.out.println("reversed");

        numbers.forEach(System.out::println);



        MyCollection<String> names = new MyCollection<>();

        names.add("Suraj");
        names.add("Rahul");
        names.add("Aman");

        System.out.println("Names: ");
        names.forEach(System.out::println);
    }
}
