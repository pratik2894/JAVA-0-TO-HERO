package Java_session_19;

import java.util.*;

public class SetPrep {
    public static void main(String[] args) {
        Set set = new HashSet();
        // 10 20 30 40 20 10
        // 10 20 30 40

        set.add(10);
        set.add(20);
        set.add(0);
        set.add(100);
        // Set is using HashSet DataStructure in backend ?
        // HashTable : buckets
        // hashFuction : hash -->
        System.out.println(set);


        // Linked hashSet ??
        // HashTable + linked-List

        // 10 , 20 , 30 , 40
        // Hashtable + hashFunction linkedList

        LinkedList linkedList = new LinkedList();
        linkedList.add(20);
        linkedList.add(10);
        linkedList.add(80);
        linkedList.add(50);

        System.out.println(linkedList);

        SortedSet sortedSet = new TreeSet();
        sortedSet.add(50);
        sortedSet.add(0);
        sortedSet.add(100);
        sortedSet.add(5);

        System.out.println(sortedSet);
    }
}
