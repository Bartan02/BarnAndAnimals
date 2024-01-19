package components.decorators;

import components.Animal;

public class TalkingDecorator extends AnimalDecorator {
    public TalkingDecorator(Animal decoratedAnimal) {
        super(decoratedAnimal);
    }

    @Override
    public String getName() {
        return super.getName() + "with intelligence";
    }

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("Good Morning sir");
    }
}
