package components;

public class Animal {
    protected Integer id;
    protected String name;
    protected Gender gender;
    public Animal(String name, String gender){
        this.name = name;
        this.gender = new Gender(gender);
    }

    public void makeSound(){
        System.out.println("Silence");
    }

    public String getName() {
        return name;
    }
}
