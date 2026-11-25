package Java_session_21;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class JavaEightFeatures implements Message {

    // 1. Default methods in interfaces
    // 2. Functional interfaces
    // --> Interfaces those who have only one abstract method
    // 3.forEach()
    // 4.Optional class : To handel missing/null value's
    // 5.Lambada Expression

    public static void main(String[] args) {
      //   Predicate
      //  Consumer
      //  Optional
        Optional<Integer> mydata = Optional.empty();
// Or if your data comes from a variable that might be null:
        String rawValue = null;
        Optional<String> mydata2 = Optional.ofNullable(rawValue);

// Safe to call methods now!
        System.out.println(mydata.orElse(1));


        // Lambada Expression

        // (parameter) -> { statement }
//        Message m = () -> {
//            System.out.println("This is pratik");
       // };
        //m.display();
//        int a=10 ;
//        int b = 20;
        Message m1 = (int a ,int b)->{
            return a+b;
        };
        Message m2 = (int a , int b)->{
            return a*b;
        };
        System.out.println( m1.sum(10 , 20));
        System.out.println(m2.sum(10,5));

    };

    @Override
    public int sum(int a, int b) {
        return 0;
    }

//    @Override
//    public void display() {
//
//    }


}
// Stream API
// filering / sorting / searching / group by
// easy Stream API
// Predicate

interface Message{
    //void display();
    int sum(int a , int b);
}
