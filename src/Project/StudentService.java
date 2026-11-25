package Project;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class StudentService implements StudentRepo{

    List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) {
        if(Objects.isNull(student)){
            throw new RuntimeException("Student cannot be null");
        }else{
            if(students.contains(student)){
                throw  new AlredyExists("Student with these details is already exist");
            }else {
                System.out.println(" .......Adding student in the system...... ");
                students.add(student);
                System.out.println("   Student added successfully !  ");
            }
        }
    }

    @Override
    public void UpdateStudent(UUID id , Student student ) {
        if(Objects.isNull(student)){
            throw new RuntimeException("Student cannot be null");
        }
        for(Student student1 : students){
            if(student1.getStudentId().equals(id)){
                System.out.println("updating student with id  " + student1.getStudentId());
                student1.setCourse(student.getCourse());
                student1.setDepartment(student.getDepartment());
                student1.setAge(student.getAge());
                student1.setGender(student.getGender());
                student1.setName(student.getName());
                System.out.println("Student updated successfully ! ");
            }
        }
//       int idx =  students.indexOf(student);
//       Student student1  = students.get(idx) ;

    }

    @Override
    public void DeleteStudent(UUID Id) {
        System.out.println("Removing the students ");
        Student mystd = null;
        for(Student student : students){
            if(student.getStudentId().equals(Id)){
                mystd = student;
            }
        }
        students.remove(mystd);
        System.out.println("Removed student");
    }

    @Override
    public void searchStudent(UUID id) {
        // For practice
    }

    @Override
    public void displayStudent() {
        System.out.println("  Displaying all students ");
        System.out.println(students.toString());
    }

    @Override
    public void CountStudents() {
        System.out.println(students.size());
    }

    @Override
    public void CountStudents(String division) {

    }


}
