
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter number of students: ");
            int n = scanner.nextInt();
            Student[] students = new Student[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Enter roll number and name: ");
                int roll = scanner.nextInt();
                String name = scanner.next();

                students[i] = new Student(roll, name);
            }

            for (Student student : students) {
                System.out.println(student.roll + " " + student.name);
            }
        }
    }
}