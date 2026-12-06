import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Service Appointment Booking");

        int choice;
        do{
            System.out.println("\n==== SERVICE APPOINTMENT BOOKING ====");
            Sytem.out.println("1. View Services and Time Slots");
            System.out.println("2. Book Appointment");
            System.out.println("3. Cancel Appointement");
            System.out.println("4 Exit");

            switch(choice) {
                case 1:
                    viewAll();
                    break;
                case 2:
                    bookAppointment();
                    break;
                case 3:
                    cancelAppointment();
                    break;
                case 4:
                    System.out.println("Thank you and Goodbye!");
                    break;
                default:
                    System.out.println("Wrong menu number. Choose 1 to 4 only");
            }
            
        }while(choice != 4);
    }
}
