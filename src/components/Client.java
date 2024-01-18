package components;

public class Client {
    private Barn barn;
    public void makeBarn(boolean isThereHeating){
        BarnBuilder barnBuilder = new BarnBuilder(false);
        if(isThereHeating) barnBuilder = new BarnBuilder(true);
        barn = barnBuilder.getResult();
    }
}
