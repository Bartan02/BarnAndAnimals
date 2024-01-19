package components.states;

import components.Barn;

public class OpenState extends State {

    OpenState(Barn barn) {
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
}
