package ejercicios_pojos.banco.apps;

import ejercicios_pojos.banco.model.Account;
import ejercicios_pojos.banco.model.Bank;
import ejercicios_pojos.banco.readers.BankReader;

import java.util.Scanner;

public class BankApp2 {
    private final Scanner sc;
    private final BankReader bankReader;

    public BankApp2(Scanner sc, BankReader bankReader) {
        this.sc = sc;
        this.bankReader = bankReader;
    }

    public void run() {
        Bank bank = bankReader.read();

        bank.showAccounts();

        Account account1 = bank.findAccount("ES0003");
        if(account1 == null) {
            System.out.println("No existe la cuenta ES0003");
        } else {
            account1.withdraw(50);
        }

        bank.showCustomerAccounts("000X");

        bank.deposit("ES0004", 300);

        Account account2 = bank.findAccount("ES0001");
        if(account2 != null) {
            account2.getCustomer().showInfo();
        } else {
            System.out.println("No existe la cuenta ES0001");
        }
    }
}
