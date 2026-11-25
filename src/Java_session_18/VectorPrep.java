package Java_session_18;

import java.util.Vector;

public class VectorPrep {
    public static void main(String[] args) {
        // Legacy class
        // ArrayList : not synchronized
        // vector : synchronized

        // thread 1  --> arrayList --> add(index : 1 )
        // thread 2  --> arrayList --> remove(index : 1)
        // ArrayList is not thread : unsynchronized

        // Vector
        // thread 1 --> Vector --> add(index : 1 )
        // thread 2 --> vector --> remove ( index : 1 )
        // Vector is thread-sage : synchronized

        Vector vector = new Vector();

        // default capacity of vector is : 10
        // vector grow's with 2X speed

        for(int i = 0 ; i<11 ; i++){
            vector.add(i);
        }
        System.out.println(vector.capacity());
        System.out.println(vector.size());

    }
}
