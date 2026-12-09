import java.util.Scanner;

public class AppointmentApp {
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
            System.out.println("4. Exit");
            choice = readInt("Choose an option (1 -4):");

            switch (choice) {
                case 1:
                    viewAll();
                    break;
                case 2:
                    bookAppointment(scheduler);
                    break;
                case 3:
                    cancelAppointment(scheduler);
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

    private static void viewAll() {
        System.out.println("\n==== SERVICES =====");
        for(Service s: services){
            s.displayInfo();
        }
        System.out.println("\n==== TIME SLOTS ====");
        schedule.displaySlots();
    }

    private static void bookAppointment(Schedulable scheduler) {

        Service chosen = null;
        while(chosen == null) {

        System.out.print("\nEnter service code: ");
        String code = input.nextLine().trim();
        chosen = findService(code);

            if(chosen == null){
                System.out.println("Service code not found. Nothing booked.");
            }
        }

       int slotNumber = 0;
       boolean slotOk = false;
       while(!slotOk){
        slotNumber = readInt("Enter slot number: (1-" + schedule.getSlotcount() + "): ");
            if(!schedule.isValidSlot(slotNumber)){
                System.out.println("Slot does not exist. Nothing was booked.");
                
            }
            else if(schedule.getSlot(slotNumber).isTaken()){
                System.out.println("That slot is already taken. Nothing was booked.");
                
            }else{
                slotOk = true;
            }
       }
       
        String name = "";
        boolean nameOk = false;
        while(!nameOk){
            System.out.print("Enter customer name: ");
            name = input.nextLine().trim();

            if(name.isEmpty()){
                System.out.println("Name cannot be empty. Nothing was booked.");
                return;
            }else if(!isLetterOnly(name)){
                System.out.println("Booking failed. Name must be letters only (no numbers or symbols). Please try again.");
            }else{
                nameOk = true;
            }

        }

        if(scheduler.book(slotNumber, name, chosen)){
                System.out.println("\nAppointment booked. Updated slots.");
                schedule.displaySlots();
                printSummary(name, chosen, schedule.getSlot(slotNumber));
            }else{
                System.out.println("Booking fail");
            }
        
    }

    private static void cancelAppointment(Schedulable scheduler) {

        boolean hasAppointment = false;
        for(int i = 1; i <= schedule.getSlotcount(); i++){
            if(schedule.getSlot(i).isTaken()){
                hasAppointment = true;
            }
        }

        if(!hasAppointment){
            System.out.println("\nThere are no appointments to cancel");
            return;
        }

        System.out.println("\n----Current Time Slot----");
        schedule.displaySlots();

        int slotNumber = 0;
        boolean slotOk = false;
        while(!slotOk){
            slotNumber = readInt("Enter slot number to cancel (1-" + schedule.getSlotcount() + "): ");

            if (!schedule.isValidSlot(slotNumber)) {
                System.out.println("Slot does not exist. Nothing was cancelled."); 
            }else if (!schedule.getSlot(slotNumber).isTaken()) {
                System.out.println("That slot has no appointment. Nothing was cancelled.");
            }else{
                slotOk = true;
            }
        }
        

        if (scheduler.cancel(slotNumber)) {
            System.out.println("\nAppointment cancelled. Updated slots:");
            schedule.displaySlots();
        } else {
            System.out.println("Cancel failed.");
        }
    }

    private static boolean isLetterOnly(String name){
        for(int i = 0; i < name.length(); i++){
            char c = name.charAt(i);
            if(!Character.isLetter(c) && c != ' '){
                return false;
            }
        }
        return true;
    }

    private static Service findService(String code){
        for (int i = 0; i <services.length; i++){
            if(services[i].getCode().equalsIgnoreCase(code)){
                return services[i];
            }
        }
        return null;
    }

    private static int readInt(String message){
        System.out.print(message);
        try{
            return Integer.parseInt(input.nextLine().trim());
        }catch(NumberFormatException e){
            System.out.println("Please type a number.");
            return -1;
        }
    }

    public static void printSummary(String customer, Service service, TimeSlot slot){
        System.out.println("\n =====APPOINTMENT SUMMARY =====");
        System.out.println("Customer:" + customer);
        System.out.println("Service: " + service.getName());
        System.out.println("Time: " + slot.getTime());
        System.out.println("--------------------------------");
        System.out.printf("Base fee: PHP %.2f%n", service.getBaseFee());
        System.out.printf("Add-ons : PHP %.2f (%s)%n ", service.computeAddOns(),service.addOnDescription());
        System.out.printf("TOTAL: PHP %.2f%n", service.computeFee());
        System.out.println("===============================");
    }
}

