package Java_session_20;

import java.io.*;

public class MyFiles {
    // File Handling
//    What is File Handling?
//    File Handling is the process of creating, reading, writing, updating, and deleting files using a programming language.

//    File	: Create, delete, and get file information
//    FileWriter :	Write character data into files
//    FileReader :	Read character data from files
//    BufferedWriter :	Efficiently write text
//    BufferedReader :	Efficiently read text


    // Types of files ??
    // .csv , .dat , .binary , .txt , .xlsx

    public static void main(String[] args)  {
        File file = new File("Pratik.txt");
        try {
            if(file.createNewFile()){
                System.out.println("File created successfully at location : " + file.getAbsolutePath());
            }
        }catch (FileNotFoundException e){
            System.out.println("File not found !! " + e.getMessage());
        }
        catch (IOException e){
            System.out.println("Exception occurred while creating file" + e.getMessage());
        }catch (Exception e){
            System.out.println("Exception Occurred !!");
        }finally {
            //file.delete();
            //System.out.println(file.getParent());
        }
        try (FileWriter fileWriter = new FileWriter(file.getAbsoluteFile())){
            FileReader fileReader = new FileReader(file.getAbsoluteFile());
            fileWriter.write('P');
            fileWriter.flush();
            //System.out.println(fileReader);
            int mydata;
            while ((mydata = fileReader.read()) != -1){
                System.out.print( (char) mydata);
            }
            fileReader.close();
        }catch (IOException e){
            System.out.println("Error while adding character ! " + e.getMessage());
        }


    }

}
