package components.states;

import components.Animal;
import components.Barn;

public abstract class State {
    protected Barn barn;

    State(Barn barn) {
    this.barn = barn;
    }

    public abstract String onOpen();
    public abstract String onClose();
    public abstract String onCheck();
    public abstract void addAnimal(Animal animal);
    public abstract void removeAnimal(Integer id);
}