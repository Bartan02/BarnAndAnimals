package components.decorators;

import components.Animal;

public class AnimalDecorator extends Animal {
    protected Animal decoratedAnimal;

    public AnimalDecorator(Animal decoratedAnimal){
        super(decoratedAnimal.getName());
        this.decoratedAnimal = decoratedAnimal;
    }

    @Override
    public String getName() {
        return decoratedAnimal.getName();
    }

    @Override
    public void makeSound() {
        decoratedAnimal.makeSound();
    }
}
