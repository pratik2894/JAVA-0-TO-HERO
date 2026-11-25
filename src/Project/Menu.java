package Project;

import java.util.Scanner;
import java.util.UUID;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        int choice;
//
//        public String toString() {
//            return "Student{" +
//                    "studentId=" + studentId +
//                    ", Name='" + Name + '\'' +
//                    ", age=" + age +
//                    ", department='" + department + '\'' +
//                    ", Division='" + Division + '\'' +
//                    ", Gender=" + Gender +
//                    ", education=" + education +
//                    ", course='" + course + '\'' +
//                    ", marks=" + marks +
//                    '}';
//        }

        do{
            System.out.println("\n====== STUDENT MANAGEMENT SYSTEM =========");
            System.out.println("1. Add student ");
            System.out.println("2. count student ");
            System.out.println("3. delete student ");
            System.out.println("4. update student ");
            System.out.println("5. Display students ");
            System.out.println("Enter your choice: " );
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1 :
                    Student student = new Student();
                    Education education = new Education();
                    education.setMarks(100);
                    education.setPastCollege("ABC");
                    education.setQualification("ABC");
                    student.setMarks(0);
                    student.setEducation(education);
                    student.setStudentId(UUID.randomUUID());
                    System.out.println("=== Enter student details === ");
                    System.out.println("Enter name");
                    String name = sc.nextLine();
                    student.setName(name);


                    System.out.println("Enter age");
                    int age = sc.nextInt();
                    sc.nextLine();
                    student.setAge(age);

                    System.out.println("Enter department");
                    String department = sc.nextLine();
                    student.setDepartment(department);

                    System.out.println("Enter division");
                    String Division = sc.nextLine();
                    student.setDivision(Division);

                    System.out.println("Enter Gender");
                    char gender = sc.next().charAt(0);
                    student.setGender(gender);

                    System.out.println("Enter Course");
                    String course  = sc.nextLine();
                    student.setCourse(course);
                    sc.nextLine();
                    studentService.addStudent(student);
                    break;
                case 2 :
                    studentService.CountStudents();
                    break;

                case 3:
                    System.out.println("Enter student id to update");
                    UUID studentid = UUID.fromString(sc.nextLine());
                    studentService.DeleteStudent(studentid);
                    break;
                case 4 :
                    System.out.println("Enter student id to update");
                    UUID id = UUID.fromString(sc.nextLine());
                    Student student2 = new Student();
                    System.out.println("Enter name");
                    student2.setName(sc.nextLine());
                    System.out.println("Enter age");
                    student2.setAge(Integer.parseInt(sc.nextLine()));
                    System.out.println("Enter department");
                    student2.setDepartment(sc.nextLine());
                    System.out.println("Enter gender");
                    student2.setGender(sc.nextLine().charAt(0));
                    System.out.println("Enter course");
                    student2.setCourse(sc.nextLine());
                    studentService.UpdateStudent(id, student2);
                    break;
                case 5 :
                    studentService.displayStudent();
                    break;
                default :
                    System.out.println("Invalid choice");

            }
        }while(choice != 0);
        System.out.println("Exiting");
        sc.close();
    }

}
