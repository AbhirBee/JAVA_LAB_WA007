import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class lab12b_CollegePlacementRegistrationSystem {

    static class Student {
        private final String usn;
        private final String name;
        private final String branch;
        private final double cgpa;

        public Student(String usn, String name, String branch, double cgpa) {
            this.usn = usn;
            this.name = name;
            this.branch = branch;
            this.cgpa = cgpa;
        }

        public String getUsn() {
            return usn;
        }

        @Override
        public String toString() {
            return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
        }
    }

    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();
        Map<String, Student> studentMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        System.out.print("1WA25CS007\n");

        do {
            System.out.println("\n--- College Placement Registration System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student by USN");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.print("Enter a valid number: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter USN: ");
                    String usn = scanner.nextLine().trim().toUpperCase();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with USN '" + usn + "' is already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = scanner.nextLine().trim();
                    System.out.print("Enter CGPA: ");
                    double cgpa = scanner.nextDouble();
                    scanner.nextLine();

                    Student student = new Student(usn, name, branch, cgpa);
                    studentList.add(student);
                    studentMap.put(usn, student);
                    System.out.println("Registered successfully.");
                }
                case 2 -> {
                    System.out.print("Enter USN to search: ");
                    String usn = scanner.nextLine().trim().toUpperCase();
                    Student student = studentMap.get(usn);
                    if (student != null) {
                        System.out.println("Found: " + student);
                    } else {
                        System.out.println("No student found with USN '" + usn + "'.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter USN to remove: ");
                    String usn = scanner.nextLine().trim().toUpperCase();
                    Student removed = studentMap.remove(usn);
                    if (removed != null) {
                        Iterator<Student> it = studentList.iterator();
                        while (it.hasNext()) {
                            if (it.next().getUsn().equals(usn)) {
                                it.remove();
                                break;
                            }
                        }
                        System.out.println("Removed record for USN '" + usn + "'.");
                    } else {
                        System.out.println("No student found with USN '" + usn + "'.");
                    }
                }
                case 4 -> {
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered yet.");
                    } else {
                        System.out.println("Registered Students:");
                        Iterator<Student> iterator = studentList.iterator();
                        int index = 1;
                        while (iterator.hasNext()) {
                            System.out.println(index++ + ". " + iterator.next());
                        }
                    }
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
