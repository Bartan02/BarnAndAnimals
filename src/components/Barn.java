package components;

public class Barn {
    protected State state;
    protected Animal[] animals;
    protected int idCounter;

    public Barn(){
        this.idCounter = 0;
    }

    public Animal[] getAnimals(){
        return this.animals;
    }
    public Animal getAnimal(Integer id){
        // TBD
    }
}
