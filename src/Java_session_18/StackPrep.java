package Java_session_18;

import java.util.Stack;

public class StackPrep {
    public static void main(String[] args) {
        Stack stack = new Stack();

        // FILO
        // LIFO
        stack.add(10);
        stack.add(20);
        stack.add(30);
        stack.add(40);

      //  System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.push(100));
        System.out.println(stack);
        for(Object obj : stack){
            System.out.println(obj);
        }

    }
}
