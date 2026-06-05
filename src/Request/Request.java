import Address.Address;
import Address.AddressViaCep;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Request {
    Address myAddress;
    public void findAddressByZipCode(String cep) throws IOException, InterruptedException {
        try {
            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String json = response.body();
            Gson gson = new Gson();
            AddressViaCep viaCep = gson.fromJson(json, AddressViaCep.class);
            myAddress = new Address(viaCep);

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public Address getMyAddress() {
        return myAddress;
    }
}