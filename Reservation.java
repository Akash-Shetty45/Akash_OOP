import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class InvalidSeatException extends Exception {
    public InvalidSeatException(String message) {
        super(message);
    }
}

public class Reservation { 
    private boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
    }

    public void reserveSeat(int seatNumber) throws InvalidSeatException, SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new InvalidSeatException("Seat number " + seatNumber + " is invalid. Choose between 1 and " + totalSeats + ".");
        }
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat number " + seatNumber + " is already booked.");
        }
        seats[seatNumber - 1] = true;
        System.out.println("Success! Seat " + seatNumber + " has been reserved.");
    }

    public void displaySeats() {
        System.out.print("Seat Status (O = Open, X = Booked): ");
        for (int i = 0; i < totalSeats; i++) {
            System.out.print((i + 1) + "[" + (seats[i] ? "X" : "O") + "] ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation system = new Reservation(5);
        boolean continueBooking = true;

        System.out.println("--- Railway Reservation Management System ---");

        while (continueBooking) {
            system.displaySeats();
            System.out.print("\nEnter seat number to reserve (1-5) or 0 to exit: ");

            try {
                int seatChoice = scanner.nextInt();

                if (seatChoice == 0) {
                    continueBooking = false;
                    System.out.println("Exiting system...");
                } else {
                    system.reserveSeat(seatChoice);
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next();
            } catch (InvalidSeatException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            } finally {
                if (continueBooking) {
                    System.out.println("Status: Booking transaction cycle completed.\n");
                } else {
                    System.out.println("Status: Session closed.");
                }
            }
        }
        scanner.close();
    }
}