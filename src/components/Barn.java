package components;

import components.states.OpenState;
import components.states.State;

import java.util.ArrayList;
import java.util.List;

public class Barn {
    protected State state;
    protected List<Animal> animals;
    protected int idCounter;
    protected boolean operational;
    public Barn(){
        this.idCounter = 0;
        this.operational = false;
        this.state = new OpenState(this);
        this.animals = new ArrayList<Animal>();
    }
    public List<Animal> getAnimals(){
        return this.animals;
    }
    public Animal getAnimal(Integer id){
        return animals.stream().filter(animal -> id.equals(animal.id)).findFirst().orElse(null);
    }
    public void changeState(State state) {
        this.state = state;
    }
    public void setOperational(boolean operational) {
        this.operational = operational;
    }
    public void addAnimal(Animal animal){
        this.state.addAnimal(animal);
    }
    public void removeAnimal(Integer id){
        this.state.removeAnimal(id);
    }
}
