package components;

public class HeatedBarn extends Barn{
    private boolean isHeating;
    public HeatedBarn(){

    }
    public boolean getHeatingSystem(){
        return this.isHeating;
    }
    public void switchHeatingSystem(){
        if(this.isHeating) this.isHeating = false;
        else this.isHeating = true;
    }
}
