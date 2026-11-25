package Java_session_20;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapPrep {
    public static void main(String[] args) {
        Map<Integer , String > student = new HashMap<>();
        student.put(1 , "Pratik");
        student.put(2 , "Harsh");
        student.put(3 , "Darshan");
        student.put(3 , "Pratik");
        student.put(null , "Nikhil");
        student.put(null , "Ram");
//        Map<Integer , String > myMap = new HashMap<>();
//        myMap.putAll(student);
//        System.out.println(student);
//        // Json
//        // {
//        // "1" : "Pratik",
//        // "2" : "Harsh
//        // }
//        System.out.println(student.containsKey(1));
//       if(student.containsKey(1)){
//           System.out.println(student.get(1));
//       }
//        System.out.println(myMap);
//        System.out.println(student.keySet());
//        System.out.println(student.remove(1));
//        System.out.println(student.replace(2 , "Ishawari"));
//        System.out.println(student.containsValue("Ishawari"));

//        for(Integer mykey : student.keySet()){
//            System.out.println(student.get(mykey));
//        }

        Map<String , Integer> myLinkedHashMap = new LinkedHashMap<>();
        myLinkedHashMap.put("MH-DS" , 1020);
        myLinkedHashMap.put("TS-GB" , 3040);
        myLinkedHashMap.put("KL-RD" , 2070);

//        for(String mykey : myLinkedHashMap.keySet()){
//            System.out.println(myLinkedHashMap.get(mykey));
//        }
//
        Map<Integer , String> myTreeMap = new TreeMap<>();
        myTreeMap.put(10 , "Pratik");
        myTreeMap.put(30 , "Ishwari");
        myTreeMap.put(0 , "Harsh");
        myTreeMap.put(5 , "Sagar");

        for(Integer mykey : myTreeMap.keySet()){
            System.out.println(myTreeMap.get(mykey));
        }
        System.out.println(myTreeMap.keySet());

    }
}
