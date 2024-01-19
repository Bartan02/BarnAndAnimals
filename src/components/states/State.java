package components.states;

import components.Barn;

public abstract class State {
    Barn barn;

    State(Barn barn) {
    this.barn = barn;
    }

    public abstract String onOpen();
    public abstract String onClose();
    public abstract String onCheck();
}