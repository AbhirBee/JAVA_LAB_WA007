import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats = new boolean[601]; // Seats 1 to 600

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 600) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1 and 600.");
        }
        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class RailwayReservationSystem_lab5 {
    public static void main(String[] args) {
        System.out.println("ABHIRAAM BHAT - WA007");
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();
        boolean keepRunning = true;

        while (keepRunning) {
            try {
                System.out.print("Enter seat number (1-600) to book: ");
                int seatNo = Integer.parseInt(sc.nextLine().trim());
                res.reserveSeat(seatNo);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer seat number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction completed.");
            }

            System.out.print("Do you want to book another seat? (y/n): ");
            String choice = sc.nextLine().trim();
            if (!choice.equalsIgnoreCase("y")) {
                keepRunning = false;
            }
        }

        sc.close();
    }
}