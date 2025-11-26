package ejercicios_pojos.banco.apps;

import ejercicios_pojos.banco.model.Account;
import ejercicios_pojos.banco.model.Bank;
import ejercicios_pojos.banco.readers.BankReader;

import java.util.Scanner;

public class BankApp1 {
    private final Scanner sc;
    private final BankReader bankReader;


    public BankApp1(Scanner sc, BankReader bankReader) {
        this.sc = sc;
        this.bankReader = bankReader;
    }

    public void run() {
        Bank bank = bankReader.read();

        Account account1 = bank.findAccount("ES0001");
        if (account1 == null) {
            System.out.println("La cuenta no existe");
        } else {
            account1.deposit(500);
        }

        Account account2 = bank.findAccount("ES0002");
        if (account2 == null) {
            System.out.println("La cuenta existe");
        } else {
            account2.withdraw(30);
        }

        boolean done = bank.transfer("ES0001", "ES0002", 500);
        if (done) {
            System.out.println("La transferencia se ha realizado correctamente");
        } else {
            System.out.println("No se ha realizado la transferencia");
        }

        account1.showInfo();
        account2.showInfo();
    }
}
