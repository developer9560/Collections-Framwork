package org.collections.generics;

public class Main {

    static void main() {
        Box<Integer> b1 = new Box<>(10);
        System.out.println(b1.getValue());
        b1.setValue(20);
        IO.println(b1.getValue());
    }
}
