public class TimeSlot {
    private String time;
    private boolean taken;
    private String customer;
    private Service service;

    public TimeSlot(String time) {
        this.time = time;
        this.taken = false;
        this.customer = "";
        this.service = null;
    }

    public String getTime() {
        return time;
    }

    public boolean isTaken() {
        return taken;
    }

    public void markTaken(String customer, Service service) {
        this.taken = true;
        this.customer = customer;
        this.service = service;
    }

    public void markOpen() {
        this.taken = false;
        this.customer = "";
        this.service = null;
    }

    public String getStatus() {
        if (taken) {
            return "Taken - " + customer + " (" + service.getName() + ")";
        } else {
            return "Open";
        }
    }
}
