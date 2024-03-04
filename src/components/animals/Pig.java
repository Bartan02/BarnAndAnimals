package components.animals;

import components.Animal;

public class Pig extends Animal {
    public Pig(String name, String gender){
        super(name, gender);
    }

    @Override
    public Pig clone() {
        return new Pig(this.name, this.gender.getGender());
    }
}
