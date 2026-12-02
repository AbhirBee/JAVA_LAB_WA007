import java.util.Scanner;

public class EmailOperations_lab8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ABHIRAAM BHAT - WA007");

        System.out.print("Enter student email address: ");
        String rawEmail = sc.nextLine();

        // 9. Trim leading/trailing spaces
        String email = rawEmail.trim();
        System.out.println("1. Trimmed email: " + email);

        // 1. Length
        System.out.println("2. Length: " + email.length());

        // 2 & 3. Username and domain
        int atIndex = email.indexOf('@');
        if (atIndex != -1 && atIndex < email.length() - 1) {
            String username = email.substring(0, atIndex);
            String domain = email.substring(atIndex + 1);
            System.out.println("3. Username: " + username);
            System.out.println("4. Domain: " + domain);
            System.out.println("5. Valid institutional domain (bmsce.ac.in)? " +
                               domain.equalsIgnoreCase("bmsce.ac.in"));
        } else {
            System.out.println("3-5. Invalid email format ('@' missing or misplaced).");
        }

        // 4. Lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("6. Lowercase email: " + lowerEmail);

        // 5. Starts with prefix (e.g., USN)
        System.out.print("Enter prefix (e.g., 1bm25cs001) to check: ");
        String prefix = sc.nextLine().trim();
        System.out.println("7. Starts with '" + prefix + "'? " +
                           lowerEmail.startsWith(prefix.toLowerCase()));

        // 6. Ends with bmsce.ac.in
        System.out.println("8. Ends with 'bmsce.ac.in'? " + lowerEmail.endsWith("bmsce.ac.in"));

        // 7. Replace domain
        String replacedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("9. Domain replaced: " + replacedEmail);

        // 8. Contains sequence
        System.out.print("Enter sequence to search (e.g., cse or 2025): ");
        String seq = sc.nextLine().trim();
        System.out.println("10. Contains '" + seq + "'? " + lowerEmail.contains(seq.toLowerCase()));

        // 10. Compare two emails ignoring case
        System.out.print("Enter second email to compare (ignoring case): ");
        String secondEmail = sc.nextLine().trim();
        System.out.println("11. Identical ignoring case? " + email.equalsIgnoreCase(secondEmail));

        sc.close();
    }
}