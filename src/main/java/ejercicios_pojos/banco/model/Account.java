package ejercicios_pojos.banco.model;

import java.util.Objects;

public class Account {
    private String iban;
    private double balance;
    private Customer customer;

    public Account(String iban, double salary, Customer customer) {
        this.iban = iban;
        this.balance = salary;
        this.customer = customer;
    }

    public void showInfo() {
        System.out.println(iban + ", " + balance + ", " + customer);
    }

    public double deposit(double amount) {
        balance += amount;

        return balance;
    }

    public double withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        }

        else {
            System.out.println("Error");
        }

        return balance;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(balance, account.balance) == 0 && Objects.equals(iban, account.iban) && Objects.equals(customer, account.customer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(iban, balance, customer);
    }

    @Override
    public String toString() {
        return "Account{" +
                "iban='" + iban + '\'' +
                ", salary=" + balance +
                ", customer='" + customer + '\'' +
                '}';
    }
}
