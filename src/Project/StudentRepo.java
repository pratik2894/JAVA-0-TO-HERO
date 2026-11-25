package Project;

import java.util.UUID;

public interface StudentRepo {

    // 1 - system should add a new student
// 2 - system should update the student data
// 3 - system should search a student
// 4 - delete student
// 5 - whole operation should be a menu-driven

    public void addStudent(Student student);
    public void UpdateStudent(UUID id , Student student);
    public void DeleteStudent(UUID id);
    public void searchStudent(UUID id);
    public void displayStudent();
    public void CountStudents();
    public void CountStudents(String division);


}
