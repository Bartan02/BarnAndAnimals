package components.animals;

import components.Animal;

public class Chicken extends Animal {
    public Chicken(String name, String gender){
        super(name, gender);
    }

    @Override
    public Chicken clone() {
        return new Chicken(this.name, this.gender.getGender());
    }
}
