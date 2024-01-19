package components;

import components.states.State;
public class Barn {
    protected State state;
    protected Animal[] animals;
    protected int idCounter;

    protected boolean operational = false;

    public Barn(){
        this.idCounter = 0;
    }

    public Animal[] getAnimals(){
        return this.animals;
    }

    public void changeState(State state) {
        this.state = state;
    }
    public void setOperational(boolean operational) {
        this.operational = operational;
    }

    public Animal getAnimal(Integer id){
        // TBD
    }
}
