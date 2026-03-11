import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Show Average");
            System.out.println("4. Show Top Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = s.nextInt();
            s.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = s.nextLine();
                    System.out.print("Enter marks: ");
                    int marks = s.nextInt();
                    manager.addStudent(name, marks);
                    break;
                case 2:
                    manager.showStudents();
                    break;
                case 3:
                    System.out.println("Average Marks: " + manager.averageMarks());
                    break;
                case 4:
                    Student top = manager.highestMarks();
                    System.out.println("Top Student: " + top.name + " (" + top.marks + ")");
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}