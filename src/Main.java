import components.Barn;
import components.Client;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        Barn yourBarn = client.makeBarn(false);
    }

}