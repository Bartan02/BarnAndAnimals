import components.Animal;
import components.Barn;
import components.Client;
import components.animals.Sheep;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        Barn yourBarn = client.makeBarn(false);
    }
}