package Address;

public class Address {
    private final String street;
    private final String neighborhood;
    private final String state;
    private final String city;
    private final String zipCode;

    public Address(AddressViaCep addressViaCep) {
        this.street = addressViaCep.logradouro();
        this.neighborhood = addressViaCep.bairro();
        this.state = addressViaCep.localidade();
        this.city = addressViaCep.uf();
        this.zipCode = addressViaCep.cep();
    }

    @Override
    public String toString() {
        return street + ", " + neighborhood + " - " + state + ", " + city + " - " + zipCode;
    }
}