public class PremiumService extends Service {

    public PremiumService(String code, String name, double baseFee, int duration){
        super(code, name, baseFee, duration);
    }

    @Override
    public double computeAddOns(){
        return (baseFee() * 0.15) + 100;
    }

    @Override
    public double computeFee(){
        return baseFee() + computeAddOns();
    }

    @Override
    public String addOnDescription(){
        return "%15 premium + priority fee";
    }

    @Override 
    public String getType(){
        return "Premium";
    }
}