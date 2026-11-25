package Java_session_18;

import java.util.LinkedList;

public class LinkedListprep {

    public static void main(String[] args) {
        // prev | value | next --->          prev | value | next -->
        //       X0001 ( node 1)                  x0002 ( node 2 )

        // null | 10 | X002 --->  X001 | 20 | x0003 ---> x002 | 30 | null
        //       X001                   X002                   X003

        // Linked list : liner data-structure
        // insertion order is maintained here

        LinkedList list = new LinkedList();
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        list.add(2 , 0);
        list.remove(2);
        System.out.println(list.get(2));

        // we dont't have to give default size to linked list
        // linked list maintain the insertion order of the elements

        // complexities of linked list
        // insertion : random location : O(n)
        // search : 0(n)
        // access : 0(1)
        // insetion : O(n)
        // deletion : O(n)

    }

}
