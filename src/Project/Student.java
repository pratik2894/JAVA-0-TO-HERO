package Project;

import java.util.UUID;

public class Student {

    // Name , id , age , department , class , Gender , Education , course , marks

    private UUID studentId;

    private String Name;

    private int age ;

    private String department;

    private String Division;

    public void setEducation(Education education) {
        this.education = education;
    }

    public Education getEducation() {
        return education;
    }

    char Gender;

    public Education education;

    private String course;

    private double marks;

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }


    public String getDivision() {
        return Division;
    }

    public void setDivision(String Division) {
        this.Division = Division;
    }

    public char getGender() {
        return Gender;
    }

    public void setGender(char gender) {
        Gender = gender;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", Name='" + Name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", Division='" + Division + '\'' +
                ", Gender=" + Gender +
                ", education=" + education +
                ", course='" + course + '\'' +
                ", marks=" + marks +
                '}';
    }
}
