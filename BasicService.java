public class BasicService extends Service {

    public BasicService(String code, String name, double baseFee, int duration){
        super(code, name, baseFee, duration);
    }

    @Override
    public double computeAddOns(){
        return 30;  
    }

    @Override
    public double computeFee(){
        return getBaseFee() + computeAddOns();
    }

    @Override
    public String addOnDescription(){
        return "Supplies Fee";
    }

    @Override
    public String getType(){
        return "Basic";
    }
}
