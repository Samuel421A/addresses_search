package Address;

import Exceptions.InvalidZipCodeException;
import Request.Request;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class AddressDisplay {
    String cep;
    ArrayList<Address> addresses = new ArrayList<>();
    Request request = new Request();

    public void readZipCode() throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("QUANTOS CEPs VOCÊ QUER CADASTRAR?");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < quantity; i++) {
            System.out.println("DIGITE UM CEP:");
            cep = scanner.nextLine();
            request.findAddressByZipCode(cep);
            addresses.add(request.getMyAddress());

            if(cep.length() > 8) {
                throw new InvalidZipCodeException("O CEP informado é inválido!");
            }
        }
    }

    public void showAddress() {
        int counter = 0;

        for (Address address : addresses) {
            counter++;
            System.out.println(counter + "º endereço: " +  address);
        }
    }
}
