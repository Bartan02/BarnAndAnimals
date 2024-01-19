import components.Animal;
import components.Barn;
import components.Client;
import components.animals.Cow;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        Barn yourBarn = client.makeBarn(false);
    }
    /*
    Animal cow = new Cow();
    cow.makeSound();

    Animal talkingCow = new TalkingDecorator(cow);
    talkingCow.makeSound();
     */
}