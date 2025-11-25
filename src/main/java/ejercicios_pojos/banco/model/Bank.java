package ejercicios_pojos.banco.model;

import java.util.Arrays;
import java.util.Objects;

public class Bank {
    private String name;
    private Account[] accounts;

    public Bank(String name, Account[] accounts) {
        this.name = name;
        this.accounts = accounts;
    }

    public Account findAccount(String iban) {
        for (Account account : accounts) {
            if (account.getIban().equals(iban)) {
                return account;
            }
        }

        return null;
    }

    public void showAccounts() {
        System.out.println("Banco " + name);
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Cuenta " + (i + 1) + ": ");
            accounts[i].showInfo();
        }
    }

    public void showAccountInfo(String iban) {
        for (Account account : accounts) {
            if (account.getIban().equals(iban)) {
                account.showInfo();
            }
        }
    }

    public void showCustomerAccounts(String nif) {
        for (Account account : accounts) {
            Customer customer = account.getCustomer();
            if (customer.getNif().equals(nif)) {
                account.showInfo();
            }
        }
    }

    public void deposit(String iban, double amount) {
        Account account = findAccount(iban);
        if (account == null) {
            System.out.println("No se encuentra la cuenta");
        }

        else {
            account.deposit(amount);
        }
    }

    public int countCustomerAccounts(String nif) {
        int cont = 0;
        for (Account account : accounts) {
            Customer customer = account.getCustomer();
            if (customer.getNif().equals(nif)) {
                cont++;
            }
        }

        return cont;
    }

    public Customer findCustomerData(String iban) {
        Account account = findAccount(iban);
        if (account != null) {
            return account.getCustomer();
        }

        return null;
    }

    public boolean transfer(String iban1, String iban2, double amount) {
        Account account1 = findAccount(iban1);
        Account account2 = findAccount(iban2);

        if (account1 != null && account2 != null) {
            if (account1.getBalance() < amount) {
                return false;
            } else {
                account1.withdraw(amount);
                account2.deposit(amount);

                return true;
            }
        }

        return false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Account[] getAccounts() {
        return accounts;
    }

    public void setAccounts(Account[] accounts) {
        this.accounts = accounts;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bank bank = (Bank) o;
        return Objects.equals(name, bank.name) && Objects.deepEquals(accounts, bank.accounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, Arrays.hashCode(accounts));
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", accounts=" + Arrays.toString(accounts) +
                '}';
    }
}
