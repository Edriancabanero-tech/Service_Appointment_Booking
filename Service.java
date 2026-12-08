public abstract class Service {
    private String code;
    private String name;
    private double baseFee;
    private int duration; 

    public Service(String code, String name, double baseFee, int duration) {
        this.code = code;
        this.name = name;
        this.baseFee = baseFee;
        this.duration = duration;
    }

    public String getCode() { 
        return code; 
    }
        
    public String getName() { 
        return name; 
    }

    public double getBaseFee() { 
        return baseFee; 
    }

    public int getDuration() { 
        return duration;
    }

    public abstract double computeFee();

    public abstract double computeAddOns();

    public abstract String addOnDescription();

    public abstract String getType();

    public void displayInfo() {
        System.out.println("Service Code: " + code);
        System.out.println("Service Name: " + name);
        System.out.println("Type: " + getType());
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Total Fee: PHP " + computeFee());
        System.out.println();
    }
}

