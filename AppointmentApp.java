import java.util.Scanner;

public class AppoinmentApp {
    private static Scanner input = new Scanner(System.in);
    private static Service[] services = new Service[4];
    private static DaySchedule schedule;

    public static void main(String[] args) {
        System.out.println("Welcome to the Service Appointment Booking");
        loadData();

        Schedulable scheduler = schedule;

        int choice;
        do{
            System.out.println("\n==== SERVICE APPOINTMENT BOOKING ====");
            System.out.println("1. View Services and Time Slots");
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

    private static void loadData() {
        services[0] = new BasicService("S01", "Haircut", 200, 30);
        services[1] = new BasicService("S02", "Shave", 120, 20);
        services[2] = new PremiumService("S03", "Hair Coloring", 800, 90);
        services[3] = new PremiumService("S04", "Spa Treatment", 1200, 120);

        TimeSlot[] slots = new TimeSlot[6];
        slots[0] = new TimeSlot("9:00 AM");
        slots[1] = new TimeSlot("10:00 AM");
        slots[2] = new TimeSlot("11:00 AM");
        slots[3] = new TimeSlot("1:00 PM");
        slots[4] = new TimeSlot("2:00 PM");
        slots[5] = new TimeSlot("3:00 PM");
        schedule = new DaySchedule(slots);
    }

    public static void printSummary(String customer, Service service, TimeSlot slot){
        System.out.println("\n =====APPOINTMENT SUMMARY =====");
        System.out.println("Customer:" + customer);
        System.out.println("Service: " + service.getName());
        System.out.println("Time: " + getTime());
        System.out.println("----------------------")
        System.out.println("Base fee: PHP %.2f%n",service.getBaseFee());
        System.out.println("Add-ons : PHP %.2f(%s)%n ",service.computeAddOns(),service.computeAddOnsDescription());
        System.out.println("TOTAL: PHP %.2f%n",service.computeFee());
        System.out.println("===============================");
    }
}

