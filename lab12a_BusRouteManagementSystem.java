import java.util.LinkedList;
import java.util.Scanner;

public class lab12a_BusRouteManagementSystem {

    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        System.out.print("1WA25CS007\n");
        do {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add bus stop at beginning");
            System.out.println("2. Add bus stop at end");
            System.out.println("3. Add bus stop at specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.print("Enter a valid number: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter bus stop name: ");
                    String stop = scanner.nextLine().trim();
                    route.addFirst(stop);
                    System.out.println("Added '" + stop + "' at the beginning of the route.");
                }
                case 2 -> {
                    System.out.print("Enter bus stop name: ");
                    String stop = scanner.nextLine().trim();
                    route.addLast(stop);
                    System.out.println("Added '" + stop + "' at the end of the route.");
                }
                case 3 -> {
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    if (index < 0 || index > route.size()) {
                        System.out.println("Invalid position.");
                    } else {
                        System.out.print("Enter bus stop name: ");
                        String stop = scanner.nextLine().trim();
                        route.add(index, stop);
                        System.out.println("Added '" + stop + "' at position " + index + ".");
                    }
                }
                case 4 -> {
                    System.out.print("Enter bus stop name to remove: ");
                    String stop = scanner.nextLine().trim();
                    if (route.remove(stop)) {
                        System.out.println("Removed '" + stop + "' from the route.");
                    } else {
                        System.out.println("Bus stop '" + stop + "' not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    if (index < 0 || index >= route.size()) {
                        System.out.println("Invalid position.");
                    } else {
                        String removed = route.remove(index);
                        System.out.println("Removed '" + removed + "' from position " + index + ".");
                    }
                }
                case 6 -> {
                    System.out.print("Enter bus stop name to search: ");
                    String stop = scanner.nextLine().trim();
                    int index = route.indexOf(stop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + stop + "' found at position " + index + ".");
                    } else {
                        System.out.println("Bus stop '" + stop + "' not found.");
                    }
                }
                case 7 -> {
                    if (route.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        System.out.println("Bus Route:");
                        for (int i = 0; i < route.size(); i++) {
                            System.out.println("-> " + route.get(i));
                        }
                    }
                }
                case 8 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        scanner.close();
    }
}
