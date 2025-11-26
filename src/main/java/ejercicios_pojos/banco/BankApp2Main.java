package ejercicios_pojos.banco;

import ejercicios_pojos.banco.apps.BankApp2;
import ejercicios_pojos.banco.model.Bank;
import ejercicios_pojos.banco.readers.AccountReader;
import ejercicios_pojos.banco.readers.BankReader;
import ejercicios_pojos.banco.readers.CustomerReader;

import java.util.Scanner;

public class BankApp2Main {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        var customerReader = new CustomerReader(sc);
        var accountReader = new AccountReader(sc, customerReader);
        var bankReader = new BankReader(sc, accountReader);
        var bankApp = new BankApp2(sc, bankReader);

        bankApp.run();
    }
}
