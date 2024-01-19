package components;

public class BarnBuilder {
    private boolean isThereHeating;
    public BarnBuilder(boolean isThereHeating){
        this.isThereHeating = isThereHeating;
    }
    public Barn getResult(){
        if(this.isThereHeating) return new HeatedBarn();
        else return new Barn();
    }
}
