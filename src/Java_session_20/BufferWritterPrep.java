package Java_session_20;

import java.io.*;

public class BufferWritterPrep {
    public static void main(String[] args) {

        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("C:/Users/PratikMohite/JAVA-0-TO-HERO/Pratik.txt"));
            bufferedWriter.write("He is kind ! ");
            bufferedWriter.append(" and good");
            bufferedWriter.flush();
            bufferedWriter.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("C:/Users/PratikMohite/JAVA-0-TO-HERO/Pratik.txt"));
            String data;
            while ((data = bufferedReader.readLine()) !=  null){
                System.out.println(data);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
