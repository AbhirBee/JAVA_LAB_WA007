public class lab9_BusReservationDemo {

    static class BusReservation {
        private final int seatNumber;
        private String bookedBy;

        public BusReservation(int seatNumber) {
            this.seatNumber = seatNumber;
        }

        public void bookUnsafe(String customer) {
            if (bookedBy == null) {
                simulateDelay(); 
                bookedBy = customer;
                System.out.println("[UNSAFE] Seat " + seatNumber + " booked by " + customer);
            } else {
                System.out.println("[UNSAFE] Seat " + seatNumber + " already taken by " + bookedBy
                        + " (" + customer + " failed)");
            }
        }

        public synchronized void bookSafe(String customer) {
            if (bookedBy == null) {
                simulateDelay();
                bookedBy = customer;
                System.out.println("[SAFE]   Seat " + seatNumber + " booked by " + customer);
            } else {
                System.out.println("[SAFE]   Seat " + seatNumber + " already taken by " + bookedBy
                        + " (" + customer + " failed)");
            }
        }

        public void reset() {
            bookedBy = null;
        }

        private void simulateDelay() {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BusReservation seat = new BusReservation(12);
        System.out.println("--- WA007 ---\n");
        
        String[] customers = {"Alice", "Bob", "Charlie", "Diana"};

        System.out.println("Without Synchronization (Race Condition):");
        runAttempt(seat, customers, false);

        seat.reset();

        System.out.println("\nWith Synchronization (Thread-Safe):");
        runAttempt(seat, customers, true);
    }

    private static void runAttempt(BusReservation seat, String[] customers, boolean safe)
            throws InterruptedException {
        Thread[] threads = new Thread[customers.length];
        for (int i = 0; i < customers.length; i++) {
            String name = customers[i];
            threads[i] = new Thread(() -> {
                if (safe) {
                    seat.bookSafe(name);
                } else {
                    seat.bookUnsafe(name);
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }
}
