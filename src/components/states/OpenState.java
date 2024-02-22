package components.states;

import components.Animal;
import components.Barn;

public class OpenState extends State {

    public OpenState(Barn barn) {
        super(barn);
    }

    @Override
    public String onClose() {
        barn.changeState(new LockedState(barn));
        return "Closed";
    }

    @Override
    public String onOpen() {
        return "Already opened...";
    }

    @Override
    public String onCheck() {
        return "Currently open";
    }

    @Override
    public void addAnimal(Animal animal) {
        this.barn.getAnimals().add(animal);
    }

    @Override
    public void removeAnimal(Integer id) {
        this.barn.getAnimals().remove(this.barn.getAnimal(id));
    }
}
