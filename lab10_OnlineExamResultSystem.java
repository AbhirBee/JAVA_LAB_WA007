import java.util.Scanner;

public class lab10_OnlineExamResultSystem {

    enum Result {
        PASS, FAIL, ABSENT
    }

    static class Student {
        private final String usn;
        private final String name;
        private final Integer marks;
        private final Result status;

        public Student(String usn, String name, int rawMarks) {
            this.usn = usn;
            this.name = name;
            this.marks = rawMarks;
            this.status = evaluateResult(this.marks);
        }

        private Result evaluateResult(Integer marksObj) {
            int score = marksObj;
            if (score == -1) {
                return Result.ABSENT;
            } else if (score >= 40) {
                return Result.PASS;
            } else {
                return Result.FAIL;
            }
        }

        public void displayResult() {
            int score = marks;
            System.out.println("\nExamination Result:-");
            System.out.println("USN    : " + usn);
            System.out.println("Name   : " + name);
            System.out.println("Marks  : " + (score == -1 ? "N/A (-1)" : score));
            System.out.println("Status : " + status);
        }
    }

    public static void main(String[] args) {
    
        System.out.print("1WA25CS007\n");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter USN: ");
            String usn = scanner.nextLine().trim();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter Marks (-1 for ABSENT): ");
            int rawMarks = scanner.nextInt();

            Student student = new Student(usn, name, rawMarks);
            student.displayResult();
        }
    }
}
