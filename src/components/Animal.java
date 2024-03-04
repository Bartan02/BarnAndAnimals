package components;

public class Animal {
    protected Integer id;
    protected String name;
    protected Gender gender;
    public Animal(String name, String gender){
        this.name = name;
        this.gender = new Gender(gender);
    }

    public Animal clone(){
        return new Animal(this.name, this.gender.getGender());
    }
}
