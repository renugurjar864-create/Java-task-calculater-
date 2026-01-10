import java.util.Scanner;

public class OnlineReservationSystem {

    static int seats = 10;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Online Reservation System ---");
            System.out.println("1. View Available Seats");
            System.out.println("2. Reserve Seat");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Seats: " + seats);
                    break;

                case 2:
                    if (seats > 0) {
                        seats--;
                        System.out.println("Seat Reserved Successfully!");
                    } else {
                        System.out.println("No seats available");
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 3);
    }
}
