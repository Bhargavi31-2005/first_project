import java.util.ArrayList;
public class GradeManager {
    ArrayList<Student> students = new ArrayList<>();
    public void addStudent(String name, int marks) {
        students.add(new Student(name, marks));
    }
    public void showStudents() {
        for (Student s : students) {
            s.display();
        }
    }
    public double averageMarks() {
        int total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        return (double) total / students.size();
    }
    public Student highestMarks() {
        Student top = students.get(0);

        for (Student s : students) {
            if (s.marks > top.marks) {
                top = s;
            }
        }

        return top;
    }
}