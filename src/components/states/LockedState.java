package components.states;

import components.Animal;
import components.Barn;

public class LockedState extends State {

    public LockedState(Barn barn) {
        super(barn);
        barn.setOperational(false);
    }

    @Override
    public String onClose() {
        return "Already closed...";
    }

    @Override
    public String onOpen() {
        barn.changeState(new OpenState(barn));
        return "Opened";
    }

    @Override
    public String onCheck() {
        return "Currently closed";
    }

    @Override
    public void addAnimal(Animal animal) {
        throw new Error("Barn is closed! Interaction with animals impossible!");
    }

    @Override
    public void removeAnimal(Integer id) {
        throw new Error("Barn is closed! Interaction with animals impossible!");
    }
}
