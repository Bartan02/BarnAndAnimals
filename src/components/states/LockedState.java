package components.states;

import components.Barn;

public class LockedState extends State {

    LockedState(Barn barn) {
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
}
