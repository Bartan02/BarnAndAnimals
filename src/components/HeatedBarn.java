package components;

public class HeatedBarn extends Barn{
    private boolean isHeating;
    public HeatedBarn(){
        super();
        this.isHeating = true;
    }
    public boolean getHeatingSystem(){
        return this.isHeating;
    }
    public void switchHeatingSystem(){
        this.isHeating = !this.isHeating;
    }
}
