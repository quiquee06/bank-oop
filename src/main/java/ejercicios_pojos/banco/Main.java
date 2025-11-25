package ejercicios_pojos.banco;

import ejercicios_pojos.banco.model.Bank;
import ejercicios_pojos.banco.readers.AccountReader;
import ejercicios_pojos.banco.readers.BankReader;
import ejercicios_pojos.banco.readers.CustomerReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        var customerReaer = new CustomerReader(sc);
        var accountReader = new AccountReader(sc, customerReaer);
        var bankReader = new BankReader(sc, accountReader);

        Bank bank = bankReader.read();

        System.out.println(bank);
    }
}
