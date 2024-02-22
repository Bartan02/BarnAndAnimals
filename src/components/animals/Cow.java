package components.animals;

import components.Animal;

public class Cow extends Animal {
    public Cow(String name, String gender){
        super(name, gender);
    }

    @Override
    public Cow clone() {
        return new Cow(this.name, this.gender.getGender());
    }
}
