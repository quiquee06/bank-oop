package ejercicios_pojos.banco.readers;

import ejercicios_pojos.banco.model.Account;
import ejercicios_pojos.banco.model.Customer;

import java.util.Scanner;

public class AccountReader {
    private final Scanner sc;
    private final CustomerReader customerReader;

    public AccountReader(Scanner sc, CustomerReader customerReader) {
        this.sc = sc;
        this.customerReader = customerReader;
    }

    public Account read() {
        System.out.println("Introduce los datos de la cuenta");
        System.out.println("IBAN:");
        String iban = sc.nextLine();

        System.out.println("Saldo:");
        double salary = sc.nextDouble();
        sc.nextLine();

        Customer customer = customerReader.read();

        return new Account(
                iban,
                salary,
                customer
        );
    }
}
