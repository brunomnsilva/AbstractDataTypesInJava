package com.brunomnsilva.stack;

public class ProgramStack {

    static final int NUM_ELEMENTS = 10000;

    static void main() {
        Stack<Integer> s = new StackLinkedList<>();
        //Stack<Integer> s = new StackArrayList<>();

        for (int i=1; i <= NUM_ELEMENTS; i++) {
            s.push(i);
        }

        System.out.println("Stack size = " + s.size());
        System.out.println("Top element = " + s.peek());

        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}
