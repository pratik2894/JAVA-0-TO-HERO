package Project;

public class Education {
    public String PastCollege;
    public int Marks;
    public String Qualification;

    public String getPastCollege() {
        return PastCollege;
    }

    public void setPastCollege(String pastCollege) {
        PastCollege = pastCollege;
    }

    public Integer getMarks() {
        return Marks;
    }

    public void setMarks(int marks) {
        this.Marks = marks;
    }

    public String getQualification() {
        return Qualification;
    }

    public void setQualification(String qualification) {
        Qualification = qualification;
    }

    @Override
    public String toString() {
        return "Education{" +
                "PastCollege='" + PastCollege + '\'' +
                ", Marks=" + Marks +
                ", Qualification='" + Qualification + '\'' +
                '}';
    }
}
