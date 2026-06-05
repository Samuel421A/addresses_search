import Address.AddressDisplay;
import Exceptions.InvalidZipCodeException;

import java.io.IOException;

public class Main {
    public static void main() throws IOException, InterruptedException {
        try {
            AddressDisplay addressDisplay = new AddressDisplay();
            addressDisplay.readZipCode();
            addressDisplay.showAddress();
        } catch (InvalidZipCodeException | IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }
}