import java.util.Scanner;

class Student {
    String usn;
    String name;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class Student_lab1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ABHIRAAM BHAT - WA007");
        System.out.print("How many students? ");
        int n = Integer.parseInt(sc.nextLine());

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i] = new Student();
            students[i].acceptDetails(sc);
        }

        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            s.displayDetails();
        }
        sc.close();
    }
}