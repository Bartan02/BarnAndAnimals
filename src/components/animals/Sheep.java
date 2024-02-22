package components.animals;

import components.Animal;

public class Sheep extends Animal {
    public Sheep(String name, String gender){
        super(name, gender);
    }

    @Override
    public Sheep clone() {
        return new Sheep(this.name, this.gender.getGender());
    }
}
