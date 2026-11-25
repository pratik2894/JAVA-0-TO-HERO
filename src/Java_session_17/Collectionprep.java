package Java_session_17;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Collectionprep {

    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList(16);

        // array list will grow always with : 1.5x
        // default size of arrayList is 10

//        arrayList.add("Pratik");
//        arrayList.add(10);
//        arrayList.add('p');
//        List arrayList1  =  List.of("Pratik Mohite" , 100 , 200);
//        arrayList.addAll(arrayList1);
//        System.out.println(arrayList.contains("Pratik Mohite"));
//        System.out.println(arrayList.get(3));


        for( int i = 0 ; i<100 ; i++){
            arrayList.add(i);
        }
// insertion operation :  first index :0(1)
// insertion operation : last index : 0(1)
// insertion operation : middle : 0(n)
// search :   O(n)
// delete : 0(1)


        for( Object list : arrayList){
            System.out.println(list);
        }

    }

}
