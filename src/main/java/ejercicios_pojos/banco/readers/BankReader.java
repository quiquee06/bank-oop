package ejercicios_pojos.banco.readers;

import ejercicios_pojos.banco.model.Account;
import ejercicios_pojos.banco.model.Bank;

import java.util.Scanner;

public class BankReader {
    private final Scanner sc;
    private final AccountReader accountReader;

    public BankReader(Scanner sc, AccountReader accountReader) {
        this.sc = sc;
        this.accountReader = accountReader;
    }

    public Bank read() {
        System.out.println("Introduce los datos del banco");
        System.out.println("Nombre:");
        String name = sc.nextLine();

        int numAccounts;
        do {
            System.out.println("¿Cuántas cuentas tiene?");
            numAccounts = sc.nextInt();
            sc.nextLine();
        } while (numAccounts < 1);

        Account[] accounts = new Account[numAccounts];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = accountReader.read();
        }

        return new Bank(
                name,
                accounts
        );
    }
}
