package ejercicios_pojos.banco.readers;

import ejercicios_pojos.banco.model.Customer;

import java.util.Scanner;

public class CustomerReader {
    private final Scanner sc;

    public CustomerReader(Scanner sc) {
        this.sc = sc;
    }

    public Customer read(){
        System.out.println("Introduce los datos del cliente");
        System.out.println("NIF:");
        String nif = sc.nextLine();

        System.out.println("Nombre:");
        String name = sc.nextLine();

        System.out.println("Apellidos:");
        String surname = sc.nextLine();

        return new Customer(
                nif,
                name,
                surname
        );
    }
}
